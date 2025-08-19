package com.ss.android.ugc.aweme.creator.btn;

import X.C1347910l4U;
import X.C1573790qwo;
import X.C299240BhP;
import Y.ACListenerS56S0100000_19;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.UriUtilKt;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.BtnActionInfo;
import com.ss.ugc.aweme.BtnData;
import com.ss.ugc.aweme.BtnTextInfo;
import com.ss.ugc.aweme.BtnUnit;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS89S0110000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class FeedBottomCreatorTrainingBtnPresenter extends FeedKtAsyncPresenter implements IFeedBottomBtnPresenter {
    public final IFeedBottomBtnAbility q;
    public C1573790qwo r;

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        return IFeedBottomBtnPresenter.DefaultImpls.provideShowTrackParams(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    public FeedBottomCreatorTrainingBtnPresenter(IFeedBottomBtnAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.q = ability;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        List<BtnUnit> list;
        BtnUnit btnUnit;
        BtnActionInfo btnActionInfo;
        String str;
        BtnUnit btnUnit2;
        BtnTextInfo btnTextInfo;
        String str2;
        String str3;
        String str4;
        boolean z;
        IFeedBottomBtnAbility iFeedBottomBtnAbility = this.q;
        Aweme aweme = LJJIZ().getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ = iFeedBottomBtnAbility.LIZ(aweme);
        if (commonBtnBasicInfoStructLIZ != null && (list = commonBtnBasicInfoStructLIZ.buttons) != null && (btnUnit = (BtnUnit) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (btnActionInfo = btnUnit.clickAction) != null && (str = btnActionInfo.schema) != null) {
            C1573790qwo c1573790qwo = new C1573790qwo(LJJIZ(), str);
            this.r = c1573790qwo;
            List<BtnUnit> list2 = commonBtnBasicInfoStructLIZ.buttons;
            if (list2 != null && (btnUnit2 = (BtnUnit) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null && (btnTextInfo = btnUnit2.content) != null && (str2 = btnTextInfo.content) != null) {
                boolean zIsNightMode = TiktokSkinHelper.isNightMode();
                List<BtnData> list3 = commonBtnBasicInfoStructLIZ.btnDatas;
                String str5 = "";
                if (list3 == null) {
                    str3 = "";
                    str4 = "";
                } else {
                    String str6 = "";
                    str3 = "";
                    str4 = "";
                    for (BtnData btnData : list3) {
                        if (Intrinsics.areEqual(btnData.key, "preview")) {
                            str2 = btnData.value;
                            if (str2 == null) {
                                str2 = "";
                            }
                        } else if (Intrinsics.areEqual(btnData.key, "case_info")) {
                            str4 = btnData.value;
                            if (str4 == null) {
                                str4 = "";
                            }
                        } else if (!zIsNightMode) {
                            if (Intrinsics.areEqual(btnData.key, "container_light_color")) {
                                str3 = btnData.value;
                                if (str3 == null) {
                                    str3 = "";
                                }
                            } else if (Intrinsics.areEqual(btnData.key, "loading_light_color") && (str6 = btnData.value) == null) {
                                str6 = "";
                            }
                        } else if (Intrinsics.areEqual(btnData.key, "container_dark_color")) {
                            str3 = btnData.value;
                            if (str3 == null) {
                                str3 = "";
                            }
                        } else if (Intrinsics.areEqual(btnData.key, "loading_dark_color") && (str6 = btnData.value) == null) {
                            str6 = "";
                        }
                    }
                    str5 = str6;
                }
                if (str5.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Uri schemaUri = c1573790qwo.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(schemaUri, "schemaUri");
                    c1573790qwo.LIZIZ = UriUtilKt.LIZ(schemaUri, "loading_bg_color", str5);
                }
                if (str3.length() > 0) {
                    Uri schemaUri2 = c1573790qwo.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(schemaUri2, "schemaUri");
                    c1573790qwo.LIZIZ = UriUtilKt.LIZ(schemaUri2, "container_bg_color", str3);
                }
                if (str2.length() != 0 && str4.length() != 0) {
                    Map<String, String> globalProps = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("selectedCase", str4));
                    Intrinsics.checkNotNullParameter(globalProps, "globalProps");
                    c1573790qwo.LJ = globalProps;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.el__res_0x7f0a2256);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C299240BhP.LIZLLL(0, 352321535, null, TuplesKt.to(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 1090519039), Float.valueOf(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, null));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS56S0100000_19(this, 53));
                    }
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ema);
                    if (textView != null) {
                        Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(getQContext().context(), "DouyinSansBold.otf", "dux_typeface");
                        if (fontSync == null) {
                            fontSync = Typeface.DEFAULT;
                        }
                        textView.setTypeface(fontSync);
                    }
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.emb);
                    if (textView2 != null) {
                        textView2.setText(str2);
                    }
                    QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: com.ss.android.ugc.aweme.creator.btn.FeedBottomCreatorTrainingBtnPresenter$onSyncBind$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Handler handlerMain = QExecutor.INSTANCE.main();
                            final FeedBottomCreatorTrainingBtnPresenter feedBottomCreatorTrainingBtnPresenter = this.a;
                            handlerMain.post(new Runnable() { // from class: com.ss.android.ugc.aweme.creator.btn.FeedBottomCreatorTrainingBtnPresenter$onSyncBind$1.1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z2;
                                    if (Intrinsics.areEqual(feedBottomCreatorTrainingBtnPresenter.LJJIZ().LJJ().getAid(), feedBottomCreatorTrainingBtnPresenter.LJJIZ().getAweme().getAid()) && C1347910l4U.LIZ(feedBottomCreatorTrainingBtnPresenter.LJJIZ())) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    FeedBottomCreatorTrainingBtnPresenter feedBottomCreatorTrainingBtnPresenter2 = feedBottomCreatorTrainingBtnPresenter;
                                    feedBottomCreatorTrainingBtnPresenter2.q.showBtn(new ALambdaS89S0110000_19(z2, feedBottomCreatorTrainingBtnPresenter2, 2));
                                }
                            });
                        }
                    });
                }
            }
        }
    }
}
