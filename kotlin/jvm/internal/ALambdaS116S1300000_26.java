package kotlin.jvm.internal;

import X.C0HAM;
import X.C0UTS;
import X.C1164030gHu;
import X.C1168140gOX;
import X.C1172810gW4;
import X.C1172860gW9;
import X.C1207210hPY;
import X.C1207240hPb;
import X.C1208070hQw;
import X.C1208080hQx;
import X.C1208130hR2;
import X.C1208160hR5;
import X.C2213508f4;
import X.C320270CaE;
import X.C776220UQf;
import X.C8398039t;
import X.C895310Yxa;
import X.C961430b18;
import X.InterfaceC1036180cxh;
import X.InterfaceC1175580gaX;
import X.InterfaceC1175590gaY;
import X.InterfaceC1208200hR9;
import X.InterfaceC1992507kW;
import Y.ACListenerS40S0100000_2;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.keva.Keva;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.helper.PhotoSearchGuideHelper;
import com.ss.android.ugc.aweme.helper.PopupShowEvent;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.OperationLikeState;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.ShareType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.voice.VoiceSearchParams;
import com.ss.android.ugc.aweme.search.module.OperationType;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes20.dex */
public class ALambdaS116S1300000_26 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS116S1300000_26 aLambdaS116S1300000_26, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C0HAM.LJFF((FragmentActivity) aLambdaS116S1300000_26.l1);
        VoiceSearchParams voiceSearchParams = (VoiceSearchParams) aLambdaS116S1300000_26.l3;
        C1172860gW9.LIZIZ(voiceSearchParams.LIZIZ, voiceSearchParams.LIZLLL, voiceSearchParams.LJ, aLambdaS116S1300000_26.s0, true);
        InterfaceC1175590gaY interfaceC1175590gaY = (InterfaceC1175590gaY) aLambdaS116S1300000_26.l2;
        if (interfaceC1175590gaY != null) {
            interfaceC1175590gaY.LIZJ((VoiceSearchParams) aLambdaS116S1300000_26.l3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS116S1300000_26 aLambdaS116S1300000_26, Object obj, Object obj2) {
        C1207210hPY c1207210hPY;
        C1208130hR2 c1208130hR2LIZLLL;
        C320270CaE c320270CaELJ;
        String str;
        C1208070hQw popupContext = (C1208070hQw) obj2;
        Intrinsics.checkNotNullParameter((C1208080hQx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(popupContext, "popupContext");
        Function1 function1 = (Function1) aLambdaS116S1300000_26.l3;
        if (function1 != null) {
            if (((InterfaceC1208200hR9) aLambdaS116S1300000_26.l1).LJFF(aLambdaS116S1300000_26.s0) == OperationLikeState.DISLIKE) {
                str = "click_dislike_cancel";
            } else {
                str = "click_dislike";
            }
            function1.invoke(str);
        }
        InterfaceC1208200hR9 interfaceC1208200hR9 = (InterfaceC1208200hR9) aLambdaS116S1300000_26.l1;
        String str2 = aLambdaS116S1300000_26.s0;
        OperationType operationType = OperationType.DISLIKE;
        C1207240hPb c1207240hPb = (C1207240hPb) aLambdaS116S1300000_26.l2;
        String strLIZ = null;
        if (c1207240hPb != null && (c1207210hPY = (C1207210hPY) c1207240hPb.c) != null && (c1208130hR2LIZLLL = c1207210hPY.LIZLLL()) != null && (c320270CaELJ = c1208130hR2LIZLLL.LJ()) != null) {
            strLIZ = c320270CaELJ.LIZ();
        }
        if (!StringExtKt.isNotNullOrEmpty(strLIZ) || strLIZ == null) {
            strLIZ = "aweme://lynxview_popup/?channel=morphling_high&bundle=search_ai_feedback%2Findex%2Ftemplate.js&group=morphling_high&dynamic=3&enable_prefetch=1&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fsearch%2Ffe%2Fdouyin%2Fmorphling_high%2Fsearch_ai_feedback%2Findex%2Ftemplate.js&alasrc=undefined&close_by_gesture=0&container_bg_color=ffffff&container_bgcolor=00000000&disable_outside_click_close=0&do_not_remove_card_after_feedback=0&doc_type=105&enable_new_feedback_ui=2&experimental_adjust_pan=1&experimental_fix_status_bar=1&fid=200010&forbidden_anim=1&hide_loading=1&hide_nav_bar=1&hide_status_bar=1&fid=200010&forbidden_anim=1&gravity=bottom&height=420&hide_loading=1&hide_nav_bar=1&hide_status_bar=1&initialquestionnum=6&is_aladdin=1&loading_bgcolor=00000000&keyboard_adjust=0&loader_name=forest&loading_bgcolor=00000000&log_pb=%7B%22impr_id%22%3A%2220241221145827CE82F80825F147ABACA7%22%7D&mask_bg_color=00000057&object_id=undefined&object_owner=undefined&object_type=undefined&popuptype=panel&radius=20&radius_use_dp=1&search_content_type=single_content&search_id=20241221145827CE82F80825F147ABACA7&search_keyword=%E6%B5%B7%E6%B0%B4%E5%80%92%E7%81%8C%E7%9A%84%E6%83%85%E5%86%B5%E6%98%AF%E5%90%A6%E4%BC%9A%E8%B6%8A%E6%9D%A5%E8%B6%8A%E4%B8%A5%E9%87%8D&search_result_id=3573754617&search_score=0&should_full_screen=1&use_popover=1";
        }
        interfaceC1208200hR9.LJIIJ(str2, operationType, new C961430b18(strLIZ, false));
        PopupWindow popupWindow = popupContext.LJII;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS116S1300000_26 aLambdaS116S1300000_26, Object obj, Object obj2) {
        ShareType shareTypeLIZJ;
        C1208070hQw popupContext = (C1208070hQw) obj2;
        Intrinsics.checkNotNullParameter((C1208080hQx) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(popupContext, "popupContext");
        Function1 function1 = (Function1) aLambdaS116S1300000_26.l3;
        if (function1 != null) {
            function1.invoke("click_share");
        }
        AiContainerScene aiContainerScene = (AiContainerScene) aLambdaS116S1300000_26.l1;
        if (aiContainerScene != null) {
            shareTypeLIZJ = C1208160hR5.LIZJ(aiContainerScene);
        } else {
            shareTypeLIZJ = ShareType.SHARE_CAN_SCROLL;
        }
        ((InterfaceC1208200hR9) aLambdaS116S1300000_26.l2).LJIIJ(aLambdaS116S1300000_26.s0, OperationType.SHARE, new C0UTS(shareTypeLIZJ, 2));
        PopupWindow popupWindow = popupContext.LJII;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS116S1300000_26 aLambdaS116S1300000_26, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        if (C776220UQf.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("91408386", null, null);
        }
        C0HAM.LJFF((FragmentActivity) aLambdaS116S1300000_26.l1);
        VoiceSearchParams voiceSearchParams = (VoiceSearchParams) aLambdaS116S1300000_26.l3;
        C1172810gW4.LJFF(voiceSearchParams.LIZIZ, voiceSearchParams.LIZLLL, voiceSearchParams.LJ, aLambdaS116S1300000_26.s0, true);
        InterfaceC1175580gaX interfaceC1175580gaX = (InterfaceC1175580gaX) aLambdaS116S1300000_26.l2;
        if (interfaceC1175580gaX != null) {
            interfaceC1175580gaX.LIZJ((VoiceSearchParams) aLambdaS116S1300000_26.l3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS116S1300000_26 aLambdaS116S1300000_26, Object obj, Object obj2) throws Throwable {
        MediaModel mediaModel;
        final String fileLocalUriPath;
        boolean z;
        boolean z2;
        int i;
        float currentFontScale;
        String strLIZLLL;
        TextPaint paint;
        List list = (List) obj2;
        if (((Boolean) obj).booleanValue()) {
            ViewGroup.LayoutParams layoutParams = null;
            if (list != null && (mediaModel = (MediaModel) list.get(0)) != null && (fileLocalUriPath = mediaModel.getFileLocalUriPath()) != null) {
                ((PhotoSearchGuideHelper) aLambdaS116S1300000_26.l3).getClass();
                if (!Keva.getRepo("KEVA_POPOVER_LAST_SHOWN").getString("KEVA_POPOVER_LAST_SHOWN_IMAGE_PATH", "").equals(fileLocalUriPath)) {
                    PhotoSearchGuideHelper photoSearchGuideHelper = (PhotoSearchGuideHelper) aLambdaS116S1300000_26.l3;
                    photoSearchGuideHelper.getClass();
                    long jLastModified = new File(fileLocalUriPath).lastModified();
                    if (System.currentTimeMillis() - jLastModified < photoSearchGuideHelper.LIZ().LJ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (jLastModified > PhotoSearchGuideHelper.LJII) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z && z2) {
                        Keva.getRepo("KEVA_POPOVER_LAST_SHOWN").storeString("KEVA_POPOVER_LAST_SHOWN_IMAGE_PATH", fileLocalUriPath);
                        final PhotoSearchGuideHelper photoSearchGuideHelper2 = (PhotoSearchGuideHelper) aLambdaS116S1300000_26.l3;
                        View view = (View) aLambdaS116S1300000_26.l2;
                        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS116S1300000_26.l1;
                        final String str = aLambdaS116S1300000_26.s0;
                        photoSearchGuideHelper2.getClass();
                        if (view != null && fragmentActivity != null && view.getVisibility() == 0) {
                            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.helper.PhotoSearchGuideHelper$tryToShowPopOver$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    String strLJJJJZ;
                                    C1168140gOX.LJIJI(fragmentActivity);
                                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "//search/photo");
                                    smartRouteBuildRoute.withParam("file_path", fileLocalUriPath);
                                    smartRouteBuildRoute.withParam("enter_method", "photo_bubble");
                                    smartRouteBuildRoute.withParam("search_type", "photo_search");
                                    EcommerceService.LIZ.getClass();
                                    EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                                    String enterSearchFrom = null;
                                    if (ecommerceServiceLIZIZ != null) {
                                        strLJJJJZ = ecommerceServiceLIZIZ.LJJJJZ(fragmentActivity);
                                    } else {
                                        strLJJJJZ = null;
                                    }
                                    smartRouteBuildRoute.withParam("enter_from", strLJJJJZ);
                                    smartRouteBuildRoute.withParam("search_scan_params", str);
                                    smartRouteBuildRoute.open();
                                    PopupClickEvent popupClickEvent = new PopupClickEvent();
                                    SearchEnterParam searchEnterParam = photoSearchGuideHelper2.LIZLLL;
                                    if (searchEnterParam != null) {
                                        enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                                    }
                                    popupClickEvent.LJJIJIIJI(enterSearchFrom);
                                    C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                                    popupClickEvent.LJ("bubble_type", "photo_search", c8398039t);
                                    popupClickEvent.LJ("click_type", "photo_click", c8398039t);
                                    popupClickEvent.post();
                                    return Unit.INSTANCE;
                                }
                            };
                            if (photoSearchGuideHelper2.LIZIZ == null) {
                                if (photoSearchGuideHelper2.LIZ().LIZJ() == 1) {
                                    i = R.layout.__res_0x7f0d30e7;
                                } else {
                                    i = R.layout.__res_0x7f0d30e6;
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity), i, null, false);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                                if (iLargeFontModeServiceLIZ != null) {
                                    currentFontScale = iLargeFontModeServiceLIZ.getCurrentFontScale();
                                } else {
                                    currentFontScale = 1.0f;
                                }
                                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_content);
                                if (textView != null) {
                                    ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                                    if (layoutParams2 != null) {
                                        layoutParams2.width = C2213508f4.LIZ(photoSearchGuideHelper2.LIZ().LIZIZ() * currentFontScale);
                                    } else {
                                        layoutParams2 = null;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
                                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                                    if (((C1164030gHu) photoSearchGuideHelper2.LJI.getValue()).LIZJ() <= jCurrentTimeMillis && jCurrentTimeMillis <= ((C1164030gHu) photoSearchGuideHelper2.LJI.getValue()).LIZ()) {
                                        strLIZLLL = ((C1164030gHu) photoSearchGuideHelper2.LJI.getValue()).LIZIZ();
                                    } else {
                                        strLIZLLL = photoSearchGuideHelper2.LIZ().LIZLLL();
                                    }
                                    textView.setText(strLIZLLL);
                                    if (photoSearchGuideHelper2.LIZ().LIZJ() == 1 && (paint = textView.getPaint()) != null) {
                                        paint.setFakeBoldText(true);
                                    }
                                }
                                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.k___res_0x7f0a4c63);
                                if (imageView != null) {
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    if (layoutParams3 != null) {
                                        layoutParams3.width = C2213508f4.LIZ(photoSearchGuideHelper2.LIZ().LIZIZ() * currentFontScale);
                                        layoutParams3.height = C2213508f4.LIZ(photoSearchGuideHelper2.LIZ().LIZIZ() * currentFontScale);
                                        layoutParams = layoutParams3;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                                    photoSearchGuideHelper2.LIZJ = imageView;
                                }
                                DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivity);
                                builder.setUseDefaultView(false);
                                builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), R.color.white));
                                builder.LJJIIZI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), R.color.__res_0x7f060183);
                                builder.setNeedShadow(true);
                                builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), R.color.__res_0x7f060265);
                                builder.LJJIII = 20.0f;
                                builder.setAutoDismissDelayMillis(photoSearchGuideHelper2.LIZ().LIZ());
                                builder.setView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0gMJ
                                    @Override // X.InterfaceC1036180cxh
                                    public final void bubbleShow() {
                                        String enterSearchFrom;
                                        PopupShowEvent popupShowEvent = new PopupShowEvent();
                                        SearchEnterParam searchEnterParam = photoSearchGuideHelper2.LIZLLL;
                                        if (searchEnterParam != null) {
                                            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                                        } else {
                                            enterSearchFrom = null;
                                        }
                                        popupShowEvent.LJJIJIIJI(enterSearchFrom);
                                        popupShowEvent.LJ("bubble_type", "photo_search", InterfaceC1992507kW.LIZ);
                                        popupShowEvent.post();
                                    }
                                };
                                builder.getClass();
                                builder.LJIJJLI = interfaceC1036180cxh;
                                photoSearchGuideHelper2.LIZIZ = builder.build();
                            }
                            ImageView imageView2 = photoSearchGuideHelper2.LIZJ;
                            Uri uriFromFile = Uri.fromFile(new File(fileLocalUriPath));
                            Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
                            if (imageView2 != null) {
                                imageView2.setImageURI(uriFromFile);
                            }
                            DuxPopover duxPopover = photoSearchGuideHelper2.LIZIZ;
                            if (duxPopover != null) {
                                duxPopover.show(view, 80, true, 0.0f, 0, (int) UIUtils.dip2Px(view.getContext(), -2.0f));
                                View contentView = duxPopover.getContentView();
                                if (contentView != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(contentView, new ACListenerS40S0100000_2(function0, 2310));
                                }
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S1300000_26(FragmentActivity fragmentActivity, VoiceSearchParams voiceSearchParams, String str, InterfaceC1175590gaY interfaceC1175590gaY, int i) {
        super(2);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.l3 = voiceSearchParams;
        this.s0 = str;
        this.l2 = interfaceC1175590gaY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS116S1300000_26(Function1 function1, Function1<? super String, Unit> function12, AiContainerScene aiContainerScene, InterfaceC1208200hR9 interfaceC1208200hR9, String str) {
        super(2);
        this.$t = str;
        this.l3 = function1;
        this.l1 = function12;
        this.l2 = aiContainerScene;
        this.s0 = interfaceC1208200hR9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS116S1300000_26(Function1 function1, Function1<? super String, Unit> function12, InterfaceC1208200hR9 interfaceC1208200hR9, String str, C1207240hPb<C1207210hPY> c1207240hPb) {
        super(2);
        this.$t = c1207240hPb;
        this.l3 = function1;
        this.l1 = function12;
        this.s0 = interfaceC1208200hR9;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S1300000_26(PhotoSearchGuideHelper photoSearchGuideHelper, View view, FragmentActivity fragmentActivity, String str, int i) {
        super(2);
        this.$t = i;
        this.l3 = photoSearchGuideHelper;
        this.l2 = view;
        this.l1 = fragmentActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S1300000_26(FragmentActivity fragmentActivity, VoiceSearchParams voiceSearchParams, String str, InterfaceC1175580gaX interfaceC1175580gaX, int i) {
        super(2);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.l3 = voiceSearchParams;
        this.s0 = str;
        this.l2 = interfaceC1175580gaX;
    }
}
