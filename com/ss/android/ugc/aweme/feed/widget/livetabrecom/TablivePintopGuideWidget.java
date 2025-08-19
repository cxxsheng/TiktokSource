package com.ss.android.ugc.aweme.feed.widget.livetabrecom;

import X.AbstractC925730a5Y;
import X.C0BE4;
import X.C1013230cMg;
import X.C10696040d;
import X.C1BYR;
import X.C2029407qT;
import X.C460350Hug;
import X.C916570Zqm;
import X.C916790Zr8;
import X.C925080a4V;
import X.C925390a50;
import X.C928000a9D;
import X.InterfaceC1009050cFw;
import X.InterfaceC1223740hqD;
import X.InterfaceC2208541BPd;
import X.InterfaceC916960ZrP;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.device.SystemPropertiesUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.livesdk.preview.base.PreviewDialogPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.shadow.text.ForegroundColorSpan;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.widget.livetabrecom.TablivePintopGuideWidget;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.live.settings.LivePintopGuideExperiment;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class TablivePintopGuideWidget extends AbstractC925730a5Y implements InterfaceC916960ZrP {
    public JSONObject o;
    public final String p = "live_pintop_matched";
    public CompositeDisposable q;

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
    }

    @Override // X.InterfaceC916960ZrP
    public final void c0() {
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        C925390a50.LIZ(this);
        CompositeDisposable compositeDisposable = this.q;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.q = null;
        this.o = null;
    }

    @Override // X.InterfaceC916960ZrP
    public final C916570Zqm Y4() {
        PreviewDialogPriority previewDialogPriority = PreviewDialogPriority.TABLIVE_PIN_TOP_GUIDE;
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        C916790Zr8 c916790Zr8 = C925080a4V.LIZ;
        return new C916570Zqm(previewDialogPriority, listEmptyList, C925080a4V.LIZIZ, C925080a4V.LIZ);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        C925390a50.LIZ(this);
        CompositeDisposable compositeDisposable = this.q;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.q = null;
        this.o = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.q = compositeDisposable;
        Disposable disposableSubscribe = C0BE4.LIZ.LIZIZ(this.p).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 553), 207));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C928000a9D.LIZ(disposableSubscribe, compositeDisposable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC916960ZrP
    public final void P2() {
        JSONObject jSONObject = this.o;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("picture_url", "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/20240313_common_pintop_snackbar_tablive.webp");
            String strOptString2 = jSONObject.optString("component_id", "pin_top_complex_snackbar_homepage_tablive");
            String strOptString3 = jSONObject.optString("tab_id", "homepage_tablive");
            String strOptString4 = jSONObject.optString("confirm_text", "确定调整");
            String strOptString5 = jSONObject.optString("title_text", "将直播频道前移 发现更多有趣直播");
            int iOptInt = jSONObject.optInt("highlight_index", 10);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strOptString5);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(jSONObject.optString("span_color_common", "#161823")));
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(jSONObject.optString("span_color_highlight", "#FE2C55")));
            spannableStringBuilder.setSpan(foregroundColorSpan, 0, iOptInt, 33);
            spannableStringBuilder.setSpan(foregroundColorSpan2, iOptInt, strOptString5.length(), 33);
            Intrinsics.checkNotNull(strOptString2);
            Intrinsics.checkNotNull(strOptString3);
            InterfaceC2208541BPd interfaceC2208541BPd = new InterfaceC2208541BPd() { // from class: X.0ama
                @Override // X.InterfaceC2208541BPd
                public final void onSuccess() {
                }

                @Override // X.InterfaceC2208541BPd
                public final void LJ(PinTopFailedReason reason, String str) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    TablivePintopGuideWidget tablivePintopGuideWidget = this.a;
                    tablivePintopGuideWidget.getClass();
                    C925390a50.LIZ(tablivePintopGuideWidget);
                }
            };
            InterfaceC1223740hqD interfaceC1223740hqD = new InterfaceC1223740hqD() { // from class: X.0amb
                @Override // X.InterfaceC1223740hqD
                public final void onShow() {
                }

                @Override // X.InterfaceC1223740hqD
                public final void LJFF(PinTopDismissReason reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    TablivePintopGuideWidget tablivePintopGuideWidget = this.a;
                    tablivePintopGuideWidget.getClass();
                    C925390a50.LIZ(tablivePintopGuideWidget);
                }
            };
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strOptString));
            C1013230cMg c1013230cMg = new C1013230cMg(strOptString2, strOptString3, interfaceC2208541BPd, interfaceC1223740hqD, 0 == true ? 1 : 0, new C1BYR(strOptString4, spannableStringBuilder, urlModel, (C10696040d) null, 24), 16);
            InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
            if (pinTopAbility != null) {
                pinTopAbility.Mo0(c1013230cMg);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.String] */
    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        String str;
        String str2;
        C2029407qT c2029407qT = LivePintopGuideExperiment.LIZ;
        if (vHPreviewContext == null || (str = vHPreviewContext.j) == null) {
            str = "";
        }
        List<String> listLIZ = ((C2029407qT) LivePintopGuideExperiment.LIZIZ.getValue()).LIZ();
        if (listLIZ != null && listLIZ.contains(str)) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (!C460350Hug.LIZ(appContextManager.getApplicationContext())) {
                Context applicationContext = appContextManager.getApplicationContext();
                if (applicationContext == null || applicationContext.getResources() == null || applicationContext.getResources().getConfiguration() == null) {
                    return true;
                }
                Map<String, String> map = C460350Hug.LIZIZ;
                synchronized (map) {
                    ?? systemProperty = ((HashMap) map).get("ro.build.characteristics");
                    String str3 = (String) systemProperty;
                    str2 = systemProperty;
                    if (str3 != null) {
                        str2 = systemProperty;
                        if (str3.length() == 0) {
                            try {
                                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext, "system_properties_cache", 0);
                                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                                String string = sharedPreferences.getString("ro.build.characteristics", null);
                                str2 = string;
                                if (string != null) {
                                    int length = string.length();
                                    str2 = string;
                                    if (length == 0) {
                                        systemProperty = SystemPropertiesUtils.getSystemProperty("ro.build.characteristics");
                                        str2 = systemProperty;
                                        if (systemProperty != 0) {
                                            int length2 = systemProperty.length();
                                            str2 = systemProperty;
                                            if (length2 > 0) {
                                                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                                Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
                                                editorEdit.putString("ro.build.characteristics", systemProperty);
                                                editorEdit.apply();
                                                str2 = systemProperty;
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.scr17", "gsyspro1insp", "java/lang/Exception", ProfileManager.VERSION);
                                str2 = systemProperty;
                            }
                        }
                    }
                }
                String str4 = str2;
                if (TextUtils.isEmpty(str4) || !Intrinsics.areEqual(str4, "tablet")) {
                    str4 = "phone";
                }
                if (!Intrinsics.areEqual("tablet", str4)) {
                    return true;
                }
            }
        }
        return false;
    }
}
