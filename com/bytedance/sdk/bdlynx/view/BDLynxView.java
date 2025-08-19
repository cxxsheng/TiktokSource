package com.bytedance.sdk.bdlynx.view;

import X.C02FO;
import X.C0XNL;
import X.C1299920jp5;
import X.C19831612bn;
import X.C19831712bo;
import X.C19831812bp;
import X.C19831912bq;
import X.C19832012br;
import X.C19832312bu;
import X.C19832712by;
import X.C19833512c6;
import X.C19834512cG;
import X.C471590IUo;
import X.InterfaceC1299910jp4;
import X.InterfaceC19830712be;
import X.InterfaceC19832112bs;
import Y.ARunnableS170S0200000_39;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bdlynx.base.ability.BDLynxHostInfo;
import com.bytedance.sdk.bdlynx.base.ability.BDLynxThreads;
import com.bytedance.sdk.bdlynx.view.BDLynxView;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class BDLynxView extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final C19831812bp a;
    public final C19831712bo b;
    public LynxView c;
    public final JSONObject d;
    public final LinkedList<TemplateData> e;
    public boolean f;
    public final C19832012br g;

    public final C19831812bp getBDLynxContext() {
        return this.a;
    }

    public final C19833512c6 getDefaultLynxViewClient() {
        return this.g;
    }

    public final LynxView getLynxView() {
        LynxView lynxView = this.c;
        if (lynxView != null) {
            return lynxView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lynxView");
        return null;
    }

    public final void setLynxView(LynxView lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "<set-?>");
        this.c = lynxView;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getLynxView(), onClickListener);
    }

    public final void setCurActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        getClass();
    }

    private final void setGlobalProps(JSONObject jSONObject) throws JSONException {
        LynxView lynxView = getLynxView();
        Object obj = jSONObject.get("__globalProps");
        if (obj != null) {
            lynxView.setGlobalProps(C471590IUo.LIZIZ((JSONObject) obj));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
    }

    public final void LIZJ(TemplateData templateData) {
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        synchronized (this.e) {
            if (!this.f) {
                this.e.add(templateData);
            } else {
                BDLynxThreads.LIZ(new ARunnableS170S0200000_39(this, templateData, 3));
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.bdl1.v.BDLynxView", "com_bytedance_sdk_bdlynx_view_BDLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final JSONObject LIZ(String str) throws JSONException {
        JSONObject jSONObject;
        if (str != null && str.length() != 0) {
            jSONObject = new JSONObject(str);
        } else {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = C19832312bu.LIZ;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
            Lazy lazy = BDLynxHostInfo.LIZ;
            jSONObject2.put("deviceId", ((InterfaceC19830712be) lazy.getValue()).getDeviceId());
            jSONObject2.put("aid", ((InterfaceC19830712be) lazy.getValue()).getAppId());
            jSONObject2.put("appName", ((InterfaceC19830712be) lazy.getValue()).getAppName());
            jSONObject2.put("appVersion", ((InterfaceC19830712be) lazy.getValue()).getVersionName());
            jSONObject2.put("deviceModel", Build.MODEL);
            jSONObject2.put("osVersion", Build.VERSION.RELEASE);
            String str2 = C19834512cG.LIZ;
            C19832312bu.LIZ = jSONObject2;
        }
        C02FO.LIZ(jSONObject2, this.d);
        jSONObject2.put("groupId", this.b.LIZ);
        jSONObject2.put("cardId", this.b.LIZIZ);
        jSONObject.put("__globalProps", jSONObject2);
        return jSONObject;
    }

    public final void LIZIZ(String url, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        synchronized (this.e) {
            this.f = false;
            this.e.clear();
        }
        JSONObject jSONObjectLIZ = LIZ(str);
        setGlobalProps(jSONObjectLIZ);
        getLynxView().renderTemplateUrl(url, String.valueOf(jSONObjectLIZ));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.12br, X.12c6, com.lynx.tasm.LynxViewClient] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.12bp, java.lang.Object] */
    public BDLynxView(final Context context, AttributeSet attributeSet) throws JSONException {
        boolean z;
        InterfaceC1299910jp4 interfaceC1299910jp4;
        Pair pairLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        C19831912bq c19831912bq = new C19831912bq(0);
        new LinkedHashMap();
        super(context, attributeSet);
        ?? r9 = new Object(context) { // from class: X.12bp
            {
                Intrinsics.checkNotNullParameter(context, "context");
                new C19831712bo(0);
                boolean z2 = context instanceof Activity;
                new ConcurrentHashMap();
                new ConcurrentHashMap();
            }
        };
        this.a = r9;
        C19831712bo c19831712bo = c19831912bq.LIZIZ;
        this.b = c19831712bo;
        LynxViewBuilder lynxViewBuilder = c19831912bq.LIZ;
        this.d = c19831912bq.LIZLLL;
        this.e = new LinkedList<>();
        InterfaceC19832112bs interfaceC19832112bs = null;
        C19832712by c19832712byLIZ = C19831612bn.LIZ(c19831712bo, null);
        boolean z2 = c19831912bq.LJ;
        boolean z3 = c19831912bq.LIZJ;
        ?? r2 = new C19833512c6() { // from class: X.12br
            @Override // X.C19833512c6, com.lynx.tasm.LynxViewClient
            public final void onRuntimeReady() {
                super.onRuntimeReady();
                BDLynxView bDLynxView = this.f;
                synchronized (bDLynxView.e) {
                    bDLynxView.f = true;
                    while (!bDLynxView.e.isEmpty()) {
                        TemplateData templateData = bDLynxView.e.removeFirst();
                        Intrinsics.checkNotNullExpressionValue(templateData, "templateData");
                        bDLynxView.LIZJ(templateData);
                    }
                }
            }
        };
        r2.a = new InterfaceC19832112bs() { // from class: X.12c0
            public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"http", "https", "file", MiPushMessage.KEY_CONTENT, "res", "data", "asset"});
            public InterfaceC19833312c4 LIZ;

            @Override // X.InterfaceC19832112bs
            public final void LIZIZ(InterfaceC19833312c4 interfaceC19833312c4) {
                Intrinsics.checkNotNullParameter(interfaceC19833312c4, "<set-?>");
                this.LIZ = interfaceC19833312c4;
            }

            public static String LIZJ(C19833012c1 c19833012c1, String str) {
                String path;
                File parentFile;
                File fileResolve;
                File fileNormalize;
                Uri uri = c19833012c1.LIZJ;
                if (uri == null || (path = uri.getPath()) == null || (parentFile = new File(path).getParentFile()) == null || (fileResolve = FilesKt__UtilsKt.resolve(parentFile, str)) == null || (fileNormalize = FilesKt__UtilsKt.normalize(fileResolve)) == null) {
                    return null;
                }
                return new Uri.Builder().scheme(uri.getScheme()).path(fileNormalize.getCanonicalPath()).build().toString();
            }

            @Override // X.InterfaceC19832112bs
            public final String LIZ(C19833012c1 rewriteInfo, String str) {
                boolean z4;
                List<String> list;
                Object next;
                String strLIZJ;
                File fileResolve;
                String canonicalPath;
                String strLIZJ2;
                Intrinsics.checkNotNullParameter(rewriteInfo, "rewriteInfo");
                if (str != null && str.length() != 0) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                InterfaceC19833312c4 interfaceC19833312c4 = null;
                if (z4) {
                    return null;
                }
                InterfaceC19833312c4 interfaceC19833312c42 = this.LIZ;
                if (interfaceC19833312c42 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
                    interfaceC19833312c42 = null;
                }
                interfaceC19833312c42.LIZIZ();
                C19833112c2 c19833112c2LIZ = C19833112c2.LIZ();
                C0UPO c0upo = new C0UPO(str, 13);
                Uri uri = Uri.parse(str);
                if ((Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https")) && (list = rewriteInfo.LIZ) != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (StringsKt__StringsJVMKt.startsWith$default(str, (String) next, false, 2, null)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    String str2 = (String) next;
                    if (str2 != null) {
                        String strSubstring = str.substring(str2.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                        String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(strSubstring, '?', (String) null, 2, (Object) null);
                        if (StringsKt__StringsKt.startsWith$default((CharSequence) strSubstringBefore$default, File.separatorChar, false, 2, (Object) null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('.');
                            sb.append(strSubstringBefore$default);
                            strSubstringBefore$default = StringBuilderCache.release(sb);
                        }
                        String str3 = rewriteInfo.LIZIZ;
                        if (str3 != null && (fileResolve = FilesKt__UtilsKt.resolve(new File(str3), strSubstringBefore$default)) != null && (canonicalPath = fileResolve.getCanonicalPath()) != null && new File(canonicalPath).exists()) {
                            strLIZJ = new Uri.Builder().scheme("file").path(canonicalPath).build().toString();
                        } else {
                            strLIZJ = LIZJ(rewriteInfo, strSubstringBefore$default);
                        }
                        if (strLIZJ != null) {
                            InterfaceC19833312c4 interfaceC19833312c43 = this.LIZ;
                            if (interfaceC19833312c43 != null) {
                                interfaceC19833312c4 = interfaceC19833312c43;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
                            }
                            c0upo.LIZ = "success";
                            c0upo.LIZJ = strLIZJ;
                            c0upo.LIZLLL = C19833112c2.LIZIZ(c19833112c2LIZ);
                            interfaceC19833312c4.LIZ(c0upo);
                            return strLIZJ;
                        }
                    }
                }
                if (uri.isRelative() && (strLIZJ2 = LIZJ(rewriteInfo, str)) != null) {
                    InterfaceC19833312c4 interfaceC19833312c44 = this.LIZ;
                    if (interfaceC19833312c44 != null) {
                        interfaceC19833312c4 = interfaceC19833312c44;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
                    }
                    c0upo.LIZ = "success";
                    c0upo.LIZJ = strLIZJ2;
                    c0upo.LIZLLL = C19833112c2.LIZIZ(c19833112c2LIZ);
                    interfaceC19833312c4.LIZ(c0upo);
                    return strLIZJ2;
                }
                InterfaceC19833312c4 interfaceC19833312c45 = this.LIZ;
                if (interfaceC19833312c45 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("monitorSession");
                    interfaceC19833312c45 = null;
                }
                c0upo.LIZLLL = C19833112c2.LIZIZ(c19833112c2LIZ);
                interfaceC19833312c45.LIZ(c0upo);
                return null;
            }
        };
        this.g = r2;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04057e});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…, R.styleable.BDLynxView)");
            z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        } else {
            z = false;
        }
        if (z2 && (interfaceC1299910jp4 = (InterfaceC1299910jp4) C1299920jp5.LIZ.LIZ(InterfaceC1299910jp4.class)) != null && (pairLIZIZ = interfaceC1299910jp4.LIZIZ()) != null) {
            lynxViewBuilder.registerModule((String) pairLIZIZ.getFirst(), (Class) pairLIZIZ.getSecond(), r9);
        }
        lynxViewBuilder.setLynxGroup(LynxGroup.Create("default", new String[]{"assets://bdlynx_core.js"}, false, z));
        LynxView lynxViewBuild = lynxViewBuilder.build(getContext());
        Intrinsics.checkNotNullExpressionValue(lynxViewBuild, "lynxViewBuilder.apply {\n…\n        }.build(context)");
        setLynxView(lynxViewBuild);
        r2.b = c19832712byLIZ;
        InterfaceC19832112bs interfaceC19832112bs2 = r2.a;
        if (interfaceC19832112bs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageUrlReWriter");
        } else {
            interfaceC19832112bs = interfaceC19832112bs2;
        }
        interfaceC19832112bs.LIZIZ(c19832712byLIZ);
        c19832712byLIZ.LJ();
        if (z3) {
            getLynxView().addLynxViewClient(r2);
        }
        addView(getLynxView(), new FrameLayout.LayoutParams(-1, -1));
    }
}
