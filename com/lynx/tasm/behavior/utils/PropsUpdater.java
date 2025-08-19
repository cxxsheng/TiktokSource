package com.lynx.tasm.behavior.utils;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.CSSPropertySetter;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.utils.PropsSetterCache;
import com.lynx.tasm.eventreport.LynxEventReporter;
import com.lynx.tasm.utils.CallStackUtil;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes46.dex */
public class PropsUpdater {
    public static final Map<Class<?>, LynxUISetter<?>> LYNX_UI_SETTER_MAP = new ConcurrentHashMap();
    public static final Map<Class<?>, ShadowNodeSetter<?>> SHADOW_NODE_SETTER_MAP = new ConcurrentHashMap();
    public static final Map<String, Settable> PRE_REGISTER_MAP = new HashMap();

    public static void clear() {
        PropsSetterCache.clear();
        SHADOW_NODE_SETTER_MAP.clear();
        LYNX_UI_SETTER_MAP.clear();
    }

    public static class FallbackLynxUISetter<T extends LynxBaseUI> implements LynxUISetter<T> {
        public final Map<String, PropsSetterCache.PropSetter> mPropSetters;

        public FallbackLynxUISetter(Class<? extends LynxBaseUI> cls) {
            this.mPropSetters = PropsSetterCache.getNativePropSettersForLynxUIClass(cls);
        }

        @Override // com.lynx.tasm.behavior.utils.LynxUISetter
        public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
            PropsSetterCache.PropSetter propSetter = this.mPropSetters.get(str);
            if (propSetter != null) {
                propSetter.updateLynxUIProp(lynxBaseUI, stylesDiffMap);
            }
        }
    }

    public static class FallbackShadowNodeSetter<T extends ShadowNode> implements ShadowNodeSetter<T> {
        public final Map<String, PropsSetterCache.PropSetter> mPropSetters;

        public FallbackShadowNodeSetter(Class<? extends ShadowNode> cls) {
            this.mPropSetters = PropsSetterCache.getNativePropSettersForShadowNodeClass(cls);
        }

        @Override // com.lynx.tasm.behavior.utils.ShadowNodeSetter
        public void setProperty(ShadowNode shadowNode, String str, StylesDiffMap stylesDiffMap) {
            PropsSetterCache.PropSetter propSetter = this.mPropSetters.get(str);
            if (propSetter != null) {
                propSetter.updateShadowNodeProp(shadowNode, stylesDiffMap);
            }
        }
    }

    public static void registerSetter(Settable settable) {
        PRE_REGISTER_MAP.put(settable.getClass().getName(), settable);
    }

    public static <T extends ShadowNode> ShadowNodeSetter<T> findNodeSetter(Class<? extends ShadowNode> cls) {
        Map<Class<?>, ShadowNodeSetter<?>> map = SHADOW_NODE_SETTER_MAP;
        ShadowNodeSetter<T> fallbackShadowNodeSetter = (ShadowNodeSetter) map.get(cls);
        if (fallbackShadowNodeSetter == null) {
            fallbackShadowNodeSetter = (ShadowNodeSetter) findGeneratedSetter(cls);
            if (fallbackShadowNodeSetter == null) {
                fallbackShadowNodeSetter = new FallbackShadowNodeSetter<>(cls);
            }
            map.put(cls, fallbackShadowNodeSetter);
        }
        return fallbackShadowNodeSetter;
    }

    public static <T> T findGeneratedSetter(Class<?> cls) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cls.getName());
        sb.append("$$PropsSetter");
        String strRelease = StringBuilderCache.release(sb);
        T t2 = (T) PRE_REGISTER_MAP.get(strRelease);
        if (t2 != null) {
            return t2;
        }
        try {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strRelease).newInstance();
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (IllegalAccessException e) {
            e = e;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Unable to instantiate methods getter for ");
            sb2.append(strRelease);
            throw new RuntimeException(StringBuilderCache.release(sb2), e);
        } catch (InstantiationException e2) {
            e = e2;
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("Unable to instantiate methods getter for ");
            sb22.append(strRelease);
            throw new RuntimeException(StringBuilderCache.release(sb22), e);
        }
    }

    public static <T extends LynxBaseUI> LynxUISetter<T> findLynxUISetter(Class<? extends LynxBaseUI> cls) {
        Map<Class<?>, LynxUISetter<?>> map = LYNX_UI_SETTER_MAP;
        LynxUISetter<T> fallbackLynxUISetter = (LynxUISetter) map.get(cls);
        if (fallbackLynxUISetter == null) {
            fallbackLynxUISetter = (LynxUISetter) findGeneratedSetter(cls);
            if (fallbackLynxUISetter == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PropsSetter not generated for class: ");
                sb.append(cls.getName());
                sb.append(". You should add module lynxProcessor");
                String strRelease = StringBuilderCache.release(sb);
                if (LynxEnv.inst().isCheckPropsSetter() && LynxEnv.inst().isLynxDebugEnabled()) {
                    throw new IllegalStateException(strRelease);
                }
                LLog.e("PropsUpdater", strRelease);
                fallbackLynxUISetter = new FallbackLynxUISetter<>(cls);
                LynxEventReporter.onEvent("lynxsdk_props_setter_fallback", new HashMap<String, Object>(cls) { // from class: com.lynx.tasm.behavior.utils.PropsUpdater.1
                    public final /* synthetic */ Class val$lynxUIClass;

                    {
                        this.val$lynxUIClass = cls;
                        put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, cls.getName());
                    }
                }, -1);
            }
            map.put(cls, fallbackLynxUISetter);
        }
        return fallbackLynxUISetter;
    }

    public static <T extends ShadowNode> void updateProps(T t2, StylesDiffMap stylesDiffMap) {
        ShadowNodeSetter shadowNodeSetterFindNodeSetter = findNodeSetter(t2.getClass());
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = stylesDiffMap.mBackingMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            shadowNodeSetterFindNodeSetter.setProperty(t2, readableMapKeySetIteratorKeySetIterator.nextKey(), stylesDiffMap);
        }
        CSSPropertySetter.updateStyles(t2, stylesDiffMap.getStyleMap());
    }

    public static void updateProps(LynxBaseUI lynxBaseUI, StylesDiffMap stylesDiffMap) {
        LynxUISetter lynxUISetterFindLynxUISetter = findLynxUISetter(lynxBaseUI.getClass());
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = stylesDiffMap.mBackingMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            try {
                lynxUISetterFindLynxUISetter.setProperty(lynxBaseUI, strNextKey, stylesDiffMap);
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error while updating property '");
                sb.append(strNextKey);
                sb.append("' in ui '");
                sb.append(lynxBaseUI.getTagName());
                sb.append("': ");
                sb.append(th);
                LynxError lynxError = new LynxError(130100, StringBuilderCache.release(sb), "", "error");
                lynxError.setCallStack(CallStackUtil.getStackTraceStringWithLineTrimmed(th));
                lynxError.setUserDefineInfo(lynxBaseUI.getPlatformCustomInfo());
                lynxBaseUI.getLynxContext().handleLynxError(lynxError);
            }
        }
        CSSPropertySetter.updateStyles(lynxBaseUI, stylesDiffMap.getStyleMap());
    }
}
