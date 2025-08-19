package com.ss.android.ugc.aweme.tools.draft.security.fragment;

import X.AbstractC764190Tra;
import X.C0TQG;
import X.C1261570ipE;
import X.C1281540jLR;
import X.C1898770zOy;
import X.C1FNM;
import X.C319530CXs;
import X.C502410JgK;
import X.C620802Nn;
import X.C751390TSs;
import X.C818860VxZ;
import X.InterfaceC1013520cN9;
import X.InterfaceC744940T3x;
import Y.ACallableS7S2100000_27;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.xbiz.CreationXBizLocalConfig;
import com.ss.android.ugc.aweme.tools.infini.core.anniex.CreativeToolsAnniexLynxView;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS15S1110000_17;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class XBizLocalCheckFragment extends Fragment implements SceneInterface {
    public static XBizLocalCheckFragment c;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tools/draft/security/fragment/XBizLocalCheckFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "XBizLocalCheckFragment";
    }

    /* loaded from: classes32.dex */
    public static final class PublishSuccessCheckDialog extends Dialog implements InterfaceC1013520cN9 {
        public static final C751390TSs Companion = new Object() { // from class: X.0TSs
        };
        public final Aweme aweme;
        public volatile List<String> checkData;
        public final Function1<Function1<? super List<String>, Unit>, Unit> dataLoader;
        public final InterfaceC744940T3x dataProvider;
        public final boolean isDebug;
        public CreativeToolsAnniexLynxView lynxContainer;

        public void com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog__hide$___twin___() {
            super.hide();
        }

        public void com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog__onStart$___twin___() {
            INVOKESPECIAL_com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog__onStop$___twin___() {
            super.onStop();
        }

        @Override // android.app.Dialog
        public void hide() {
            com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        public final File createTmpJpgDir() {
            File fileLIZ = C1898770zOy.LIZ(C1FNM.LJ.LIZ, false);
            if (!fileLIZ.exists() && !fileLIZ.mkdirs()) {
                return null;
            }
            return fileLIZ;
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PublishSuccessCheckDialog publishSuccessCheckDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(publishSuccessCheckDialog, false);
            }
            publishSuccessCheckDialog.com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog__hide$___twin___();
        }

        public static void com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PublishSuccessCheckDialog publishSuccessCheckDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(publishSuccessCheckDialog, true);
            }
            publishSuccessCheckDialog.com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog__onStart$___twin___();
        }

        public static void com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PublishSuccessCheckDialog publishSuccessCheckDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(publishSuccessCheckDialog, false);
            }
            publishSuccessCheckDialog.com_ss_android_ugc_aweme_tools_draft_security_fragment_XBizLocalCheckFragment$PublishSuccessCheckDialog__onStop$___twin___();
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setContentView(R.layout.__res_0x7f0d0ba6);
            setCancelable(false);
            setCanceledOnTouchOutside(false);
            View viewFindViewById = findViewById(R.id.r4d);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            final CreativeToolsAnniexLynxView creativeToolsAnniexLynxView = (CreativeToolsAnniexLynxView) viewFindViewById;
            this.lynxContainer = creativeToolsAnniexLynxView;
            if (creativeToolsAnniexLynxView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxContainer");
                creativeToolsAnniexLynxView = null;
            }
            String strLIZ = ((C1281540jLR) CreationXBizLocalConfig.LIZIZ.getValue()).LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            creativeToolsAnniexLynxView.LIZ(strLIZ, new AbstractC764190Tra() { // from class: X.0Trb
            }, new ALambdaS868S0100000_37(this, 448));
            List eventNames = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"event.studio_xbiz.lynx_2_client.exit_check", "event.studio_xbiz.lynx_2_client.check_result"});
            Intrinsics.checkNotNullParameter(eventNames, "eventNames");
            JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.0cN8
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    String strLIZIZ;
                    String string;
                    String string2;
                    String sessionId;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    C1013500cN7 c1013500cN7 = C1013500cN7.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receive js event, eventName=");
                    sb.append(jsEvent.getEventName());
                    sb.append(", eventParams=");
                    XReadableMap params = jsEvent.getParams();
                    Map<String, Object> map = null;
                    if (params != null) {
                        strLIZIZ = C399680Ff1.LIZIZ(params);
                    } else {
                        strLIZIZ = null;
                    }
                    sb.append(strLIZIZ);
                    ToolsLogUtil.i(c1013500cN7, StringBuilderCache.release(sb));
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null && (string = params2.getString("containerID")) != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(string)) {
                        XReadableMap params3 = jsEvent.getParams();
                        if (params3 != null) {
                            string2 = params3.getString("containerID");
                        } else {
                            string2 = null;
                        }
                        AnnieXLynxView lynxView = creativeToolsAnniexLynxView.getLynxView();
                        if (lynxView != null) {
                            sessionId = lynxView.getSessionId();
                        } else {
                            sessionId = null;
                        }
                        if (Intrinsics.areEqual(string2, sessionId)) {
                            InterfaceC1013520cN9 interfaceC1013520cN9 = this;
                            String eventName = jsEvent.getEventName();
                            XReadableMap params4 = jsEvent.getParams();
                            if (params4 != null) {
                                map = params4.toMap();
                            }
                            interfaceC1013520cN9.onReceiveJsEvent(new C319530CXs(eventName, map));
                        }
                    }
                }
            };
            Iterator it = eventNames.iterator();
            while (it.hasNext()) {
                EventCenter.registerJsEventSubscriber((String) it.next(), jsEventSubscriber);
            }
            this.dataLoader.invoke(new ALambdaS902S0100000_18(this, 427));
        }

        @Override // X.InterfaceC1013520cN9
        public void onReceiveJsEvent(C319530CXs jsEvent) {
            InterfaceC744940T3x interfaceC744940T3x;
            Object obj;
            String str;
            Boolean bool;
            Object obj2;
            Object obj3;
            String str2;
            String str3;
            Boolean bool2;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            C0TQG.LJIIZILJ("Creation.XBizLocalCheckFragment", new ALambdaS838S0100000_7(jsEvent, 1085));
            String str4 = jsEvent.LIZ;
            boolean zBooleanValue = false;
            String str5 = "";
            Object obj4 = null;
            if (Intrinsics.areEqual(str4, "event.studio_xbiz.lynx_2_client.exit_check")) {
                Map<String, Object> map = jsEvent.LIZIZ;
                if (map != null) {
                    obj2 = map.get("is_success");
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof Boolean) && (bool2 = (Boolean) obj2) != null) {
                    zBooleanValue = bool2.booleanValue();
                }
                Map<String, Object> map2 = jsEvent.LIZIZ;
                if (map2 != null) {
                    obj3 = map2.get("error_msg");
                } else {
                    obj3 = null;
                }
                if (!(obj3 instanceof String) || (str2 = (String) obj3) == null) {
                    str2 = "";
                }
                Map<String, Object> map3 = jsEvent.LIZIZ;
                if (map3 != null) {
                    obj4 = map3.get("user_email");
                }
                if ((obj4 instanceof String) && (str3 = (String) obj4) != null) {
                    str5 = str3;
                }
                if (!zBooleanValue && !this.isDebug) {
                    makeChat(str2, str5);
                }
                dismiss();
                return;
            }
            if (!Intrinsics.areEqual(str4, "event.studio_xbiz.lynx_2_client.check_result") || (interfaceC744940T3x = this.dataProvider) == null) {
                return;
            }
            Map<String, Object> map4 = jsEvent.LIZIZ;
            if (map4 != null) {
                obj = map4.get("is_success");
            } else {
                obj = null;
            }
            if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                zBooleanValue = bool.booleanValue();
            }
            Map<String, Object> map5 = jsEvent.LIZIZ;
            if (map5 != null) {
                obj4 = map5.get("error_msg");
            }
            if ((obj4 instanceof String) && (str = (String) obj4) != null) {
                str5 = str;
            }
            CreativeMonitorExperiment.LJII("xbiz_local_check_result", new ALambdaS15S1110000_17(zBooleanValue, str5, interfaceC744940T3x, 8));
        }

        private final void makeChat(String str, String str2) {
            Task.call(new ACallableS7S2100000_27(this, str, str2, 3), Task.BACKGROUND_EXECUTOR);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PublishSuccessCheckDialog(Context context, BaseShortVideoContext baseShortVideoContext, Aweme aweme, boolean z, Function1<? super Function1<? super List<String>, Unit>, Unit> function1) {
            InterfaceC744940T3x interfaceC744940T3xD0;
            super(context, R.style.__res_0x7f1204ef);
            this.aweme = aweme;
            this.isDebug = z;
            this.dataLoader = function1;
            if (baseShortVideoContext != null) {
                interfaceC744940T3xD0 = CreationReviewerExtKt.D0(baseShortVideoContext);
            } else {
                interfaceC744940T3xD0 = null;
            }
            this.dataProvider = interfaceC744940T3xD0;
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
                window.requestFeature(1);
                window.setLayout(-1, -1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), new ViewGroup.LayoutParams(-1, -1));
            }
        }
    }

    public static final class PublishMonitor implements PublishCallback {
        public static final PublishMonitor INSTANCE = new PublishMonitor();

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public String getTag() {
            return "XBizLocalCheckFragment.PublishMonitor";
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onNoClickProgress(int i, PublishModel publishModel) {
            PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onProgress(int i, PublishModel publishModel) {
            PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onStageUpdateV2(String str, float f) {
            PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onFinish(EndResult result, PublishModel model) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(model, "model");
            PublishCallback.DefaultImpls.onFinish(this, result, model);
            if ((result instanceof C502410JgK) && (model.getEditModel() instanceof CreationData)) {
                C620802Nn.LIZ(new ALambdaS543S0200000_18(result, model, 36));
            }
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        @Deprecated(message = "请使用onStageUpdateV2")
        public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
            PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12ce, viewGroup, false);
    }
}
