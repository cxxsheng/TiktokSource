package kotlin.jvm.internal;

import X.AnonymousClass1970;
import X.C146D;
import X.C1567480qmd;
import X.C1572920qvP;
import X.C1572980qvV;
import X.C1673830tYA;
import X.C191N;
import X.C191S;
import X.C191X;
import X.C191Y;
import X.C192P;
import X.C192Q;
import X.C192U;
import X.C196H;
import X.C196I;
import X.C196P;
import X.C196Y;
import X.C19818112Zc;
import X.C19B0;
import X.C19B3;
import X.C19EJ;
import X.C19EK;
import X.C21328318Ry;
import X.C21393418h7;
import X.C21394118hE;
import X.C21394218hF;
import X.C21406118jA;
import X.C21407918jS;
import X.C215122190r;
import X.C215161192e;
import X.C215293197g;
import X.C21539019Az;
import X.C21628019dr;
import X.InterfaceC21506818zP;
import X.InterfaceC215114190j;
import X.InterfaceC21551019Fp;
import X.InterfaceC21575019Ov;
import X.InterfaceC21628119ds;
import X.InterfaceC877700YOn;
import Y.ARunnableS380S0100000_44;
import Y.ARunnableS47S0101000_44;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewStub;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy;
import com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.extension.DrawAdUIExtension;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.MannorSlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.button.ButtonAdBottomLabelView;
import com.ss.android.ugc.aweme.commercialize.button.NativeButtonComponent;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.ComponentShowSecondsAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.QponQuickSlideShowSecondAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.QuickSlideComponentShowExp;
import com.ss.android.ugc.aweme.commercialize.pitaya.controller.QuickSlideModelController;
import com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.LongClickInfo;
import com.ss.android.ugc.aweme.feed.model.PreloadResources;
import com.ss.android.ugc.aweme.feed.model.SummerCharge;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.widget.mannor.LivePreviewCommonMannorWidget;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdComponentResp;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService;
import com.ss.android.ugc.aweme.template.MusicBeatTemplateAnchor;
import com.ss.android.ugc.aweme.template.ToolsTemplateServiceImpl;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class ALambdaS318S0300000_44 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS318S0300000_44(C191N c191n, Aweme aweme, C192U c192u, int i) {
        super(0);
        this.$t = i;
        this.l2 = c191n;
        this.l1 = aweme;
        this.l0 = c192u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS318S0300000_44(Context context, Aweme aweme, C192U c192u, int i) {
        super(0);
        this.$t = i;
        this.l2 = context;
        this.l1 = aweme;
        this.l0 = c192u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS318S0300000_44(GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, int i) {
        super(0);
        this.$t = i;
        this.l2 = gamePromoteFeedAnchorImpl;
        this.l1 = videoItemParams;
        this.l0 = qUIModuleBusinessScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS318S0300000_44(FeedRightMenu feedRightMenu, View view, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l2 = feedRightMenu;
        this.l1 = view;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS318S0300000_44(FollowStatus followStatus, C196H c196h, C146D c146d, int i) {
        super(0);
        this.$t = i;
        this.l0 = followStatus;
        this.l2 = c196h;
        this.l1 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS318S0300000_44(MusicBeatTemplateAnchor musicBeatTemplateAnchor, Activity activity, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = musicBeatTemplateAnchor;
        this.l1 = activity;
        this.l0 = bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS318S0300000_44 aLambdaS318S0300000_44) {
        GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl = (GamePromoteFeedAnchorImpl) aLambdaS318S0300000_44.l2;
        gamePromoteFeedAnchorImpl.d = true;
        gamePromoteFeedAnchorImpl.LJJIJIIJI((VideoItemParams) aLambdaS318S0300000_44.l1, (QUIModuleBusinessScene) aLambdaS318S0300000_44.l0, "game_promote_anchor_entrance_full_show");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS318S0300000_44 aLambdaS318S0300000_44) {
        Map<FeedRightMenu, InterfaceC21628119ds> map = C21628019dr.LIZ;
        InterfaceC21628119ds interfaceC21628119ds = (InterfaceC21628119ds) ((LinkedHashMap) C21628019dr.LIZ).get((FeedRightMenu) aLambdaS318S0300000_44.l2);
        if (interfaceC21628119ds != null) {
            interfaceC21628119ds.LIZ((View) aLambdaS318S0300000_44.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS318S0300000_44 aLambdaS318S0300000_44) {
        FeedRawAdLogServiceImpl.LJLLI().LJIL((Context) aLambdaS318S0300000_44.l2, (Aweme) aLambdaS318S0300000_44.l1);
        ((C192U) aLambdaS318S0300000_44.l0).LIZJ(true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS318S0300000_44 aLambdaS318S0300000_44) {
        ReentrantLock reentrantLock = ((AdLpSecResourceProxy) aLambdaS318S0300000_44.l2).LJIJ;
        reentrantLock.lock();
        try {
            AdLpSecResourceProxy adLpSecResourceProxy = (AdLpSecResourceProxy) aLambdaS318S0300000_44.l2;
            List<C21328318Ry> list = adLpSecResourceProxy.LJIIZILJ;
            ArrayList arrayList = (ArrayList) list;
            arrayList.add(new C21328318Ry((WebResourceRequest) aLambdaS318S0300000_44.l1, adLpSecResourceProxy.LJ));
            reentrantLock.unlock();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS318S0300000_44 aLambdaS318S0300000_44) {
        ((C21539019Az) aLambdaS318S0300000_44.l2).LIZIZ((C191X) aLambdaS318S0300000_44.l0, ((C19B3) ComponentShowSecondsAB.LIZIZ.getValue()).LIZLLL(), ((C146D) aLambdaS318S0300000_44.l1).getAweme(), false, (C146D) aLambdaS318S0300000_44.l1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS318S0300000_44 aLambdaS318S0300000_44) {
        NewMvItem newMvItemBlockingFirst;
        BehaviorSubject<NewMvItem> behaviorSubject = ((MusicBeatTemplateAnchor) aLambdaS318S0300000_44.l2).z;
        if (behaviorSubject != null && (newMvItemBlockingFirst = behaviorSubject.blockingFirst()) != null) {
            CutsameDataItem cutsameDataItem = newMvItemBlockingFirst.getCutsameDataItem();
            if (cutsameDataItem != null) {
                cutsameDataItem.setFragmentCount(((MusicBeatTemplateAnchor) aLambdaS318S0300000_44.l2).E);
            }
            IToolsTemplateService iToolsTemplateServiceLIZ = ToolsTemplateServiceImpl.LIZ();
            Activity activity = (Activity) aLambdaS318S0300000_44.l1;
            iToolsTemplateServiceLIZ.startChooseMediaAlbumForCutsame(activity, newMvItemBlockingFirst, (Bundle) aLambdaS318S0300000_44.l0, AFLambdaS342S0000000_44.get$arr$(918), new ALambdaS939S0100000_2(activity, 73));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS318S0300000_44 aLambdaS318S0300000_44) {
        ((DrawAdUIExtension) aLambdaS318S0300000_44.l2).sendDialogEvent("pop_click", new JSONObject().putOpt("button_name", "exit"));
        ((DrawAdUIExtension) aLambdaS318S0300000_44.l2).isExitDialogShowing = false;
        ((Ref.BooleanRef) aLambdaS318S0300000_44.l0).element = true;
        ((InterfaceC21575019Ov) aLambdaS318S0300000_44.l1).resume();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS318S0300000_44 aLambdaS318S0300000_44) {
        LiveAdComponentResp liveAdComponentResp = (LiveAdComponentResp) aLambdaS318S0300000_44.l2;
        String strLJJLIIIJLJLI = null;
        if (liveAdComponentResp != null && liveAdComponentResp.LJJLIIIJLJLI() != null) {
            InterfaceC21551019Fp interfaceC21551019Fp = (InterfaceC21551019Fp) aLambdaS318S0300000_44.l0;
            if (interfaceC21551019Fp != null) {
                LiveAdComponentResp liveAdComponentResp2 = (LiveAdComponentResp) aLambdaS318S0300000_44.l2;
                if (liveAdComponentResp2 != null) {
                    strLJJLIIIJLJLI = liveAdComponentResp2.LJJLIIIJLJLI();
                }
                interfaceC21551019Fp.onSuccess(strLJJLIIIJLJLI, (String) ((Ref.ObjectRef) aLambdaS318S0300000_44.l1).element);
            }
        } else {
            InterfaceC21551019Fp interfaceC21551019Fp2 = (InterfaceC21551019Fp) aLambdaS318S0300000_44.l0;
            if (interfaceC21551019Fp2 != null) {
                interfaceC21551019Fp2.onFailed((String) ((Ref.ObjectRef) aLambdaS318S0300000_44.l1).element, new Exception("data is empty"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS318S0300000_44 aLambdaS318S0300000_44) {
        ViewStub viewStub;
        List<String> urlList;
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        PreloadResources preloadResources;
        UrlModel alphaVideoUrl;
        Context context = (Context) aLambdaS318S0300000_44.l0;
        Fragment fragment = (Fragment) aLambdaS318S0300000_44.l1;
        View rootView = ((C21394218hF) aLambdaS318S0300000_44.l2).a.getRootView();
        Aweme aweme = ((C21394218hF) aLambdaS318S0300000_44.l2).a.getAweme();
        C1572920qvP c1572920qvPLIZ = null;
        if (!C21393418h7.LIZJ(aweme)) {
            return null;
        }
        if (rootView != null) {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._2u_res_0x7f0a04d5);
        } else {
            viewStub = null;
        }
        SummerCharge summerChargeLIZ = C21393418h7.LIZ(aweme);
        if (summerChargeLIZ != null && (preloadResources = summerChargeLIZ.getPreloadResources()) != null && (alphaVideoUrl = preloadResources.getAlphaVideoUrl()) != null) {
            urlList = alphaVideoUrl.getUrlList();
        } else {
            urlList = null;
        }
        boolean zLJJJ = CommonAdDataBaseUtils.LJJJ(aweme);
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null && splashInfo.isShown()) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZIZ = C21393418h7.LIZIZ(aweme);
        if (aweme != null) {
            c1572920qvPLIZ = C1567480qmd.LIZ(aweme);
        }
        return new C21406118jA(context, fragment, viewStub, urlList, zLJJJ, z, zLIZIZ, c1572920qvPLIZ, new C21394118hE(rootView, aweme));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS318S0300000_44 aLambdaS318S0300000_44) {
        String strLIZJ;
        User author;
        C215161192e c215161192eLIZ;
        C192Q c192q = ((C191N) aLambdaS318S0300000_44.l2).LIZIZ;
        if (c192q == null || (c215161192eLIZ = c192q.LIZ()) == null || (strLIZJ = c215161192eLIZ.LIZJ()) == null) {
            strLIZJ = "";
        }
        if (((Aweme) aLambdaS318S0300000_44.l1).isAd() && (author = ((Aweme) aLambdaS318S0300000_44.l1).getAuthor()) != null && author.isLive()) {
            C196Y.LIZIZ.LJIIIIZZ((Aweme) aLambdaS318S0300000_44.l1, strLIZJ);
        }
        C192U c192u = (C192U) aLambdaS318S0300000_44.l0;
        Aweme aweme = (Aweme) aLambdaS318S0300000_44.l1;
        c192u.LIZIZ(3);
        c192u.LIZJ(C215293197g.LIZIZ.LJJIIJZLJL(AwemeRawAdExtensions.LIZIZ(aweme)), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS318S0300000_44 aLambdaS318S0300000_44) {
        Boolean boolValueOf;
        PTYTaskData pTYTaskData;
        JSONObject params;
        Integer numValueOf;
        PTYTaskData pTYTaskData2;
        QuickSlideModelController quickSlideModelController = (QuickSlideModelController) aLambdaS318S0300000_44.l2;
        Aweme aweme = (Aweme) aLambdaS318S0300000_44.l0;
        C192P c192p = (C192P) aLambdaS318S0300000_44.l1;
        quickSlideModelController.getClass();
        Lazy lazy = QuickSlideComponentShowExp.LIZIZ;
        if (((C19B0) lazy.getValue()).LIZJ()) {
            C191X c191xLIZJ = C191S.LIZJ(aweme);
            if (c191xLIZJ.LIZ > 0 && C191S.LJFF(aweme)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("minimumShowSeconds: ");
                sb.append(c191xLIZJ.LIZ);
                sb.append(", success: ");
                JSONObject params2 = null;
                if (c192p != null) {
                    boolValueOf = Boolean.valueOf(c192p.LIZ);
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(", quick slide params: ");
                if (c192p != null && (pTYTaskData2 = c192p.LIZIZ) != null) {
                    params2 = pTYTaskData2.getParams();
                }
                sb.append(params2);
                sb.append(", show sec setting: ");
                sb.append(((C19B0) lazy.getValue()).LIZIZ());
                StringBuilderCache.release(sb);
                if (c192p != null && c192p.LIZ && (pTYTaskData = c192p.LIZIZ) != null && (params = pTYTaskData.getParams()) != null && (numValueOf = Integer.valueOf(params.optInt("slow_slide", -1))) != null && numValueOf.intValue() == 0) {
                    C191Y c191y = quickSlideModelController.LIZ;
                    if (c191y != null) {
                        c191y.e = c191xLIZJ;
                    }
                    C191Y c191y2 = quickSlideModelController.LIZ;
                    if (c191y2 != null) {
                        c191y2.c = c191xLIZJ.LIZ - ((C19B0) lazy.getValue()).LIZIZ();
                    }
                    C191Y c191y3 = quickSlideModelController.LIZ;
                    if (c191y3 != null) {
                        c191y3.d = false;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS318S0300000_44 aLambdaS318S0300000_44) {
        Boolean boolValueOf;
        PTYTaskData pTYTaskData;
        QuickSlideModelController quickSlideModelController = (QuickSlideModelController) aLambdaS318S0300000_44.l2;
        Aweme aweme = (Aweme) aLambdaS318S0300000_44.l0;
        C192P c192p = (C192P) aLambdaS318S0300000_44.l1;
        quickSlideModelController.getClass();
        if (!((C19B0) QuickSlideComponentShowExp.LIZIZ.getValue()).LIZJ()) {
            C191X c191xLIZJ = C191S.LIZJ(aweme);
            if (c191xLIZJ.LIZ > 0 && C191S.LJFF(aweme)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("minimumShowSeconds: ");
                sb.append(c191xLIZJ.LIZ);
                sb.append(", success: ");
                JSONObject params = null;
                if (c192p != null) {
                    boolValueOf = Boolean.valueOf(c192p.LIZ);
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(", quick slide params: ");
                if (c192p != null && (pTYTaskData = c192p.LIZIZ) != null) {
                    params = pTYTaskData.getParams();
                }
                sb.append(params);
                StringBuilderCache.release(sb);
                if (c192p != null && c192p.LIZ) {
                    C191Y c191y = quickSlideModelController.LIZ;
                    if (c191y != null) {
                        c191y.e = c191xLIZJ;
                    }
                    C191Y c191y2 = quickSlideModelController.LIZ;
                    if (c191y2 != null) {
                        c191y2.c = c191xLIZJ.LIZ - ((Number) QponQuickSlideShowSecondAB.LIZ.getValue()).intValue();
                    }
                    C191Y c191y3 = quickSlideModelController.LIZ;
                    if (c191y3 != null) {
                        c191y3.d = false;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS318S0300000_44 aLambdaS318S0300000_44) throws JSONException {
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        C146D c146d;
        AwemeRawAd awemeRawAdLIZIZ2;
        View viewRealView;
        InterfaceC877700YOn interfaceC877700YOnLJIIJ = ((InterfaceC21506818zP) aLambdaS318S0300000_44.l1).LJIIJ();
        if (interfaceC877700YOnLJIIJ != null && (viewRealView = interfaceC877700YOnLJIIJ.realView()) != null) {
            viewRealView.setVisibility(0);
        }
        InterfaceC215114190j interfaceC215114190j = ((LivePreviewCommonMannorWidget) aLambdaS318S0300000_44.l2).r;
        C146D c146d2 = null;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.LJ("feedCardStartUnfold", null);
        }
        ComponentData componentData = (ComponentData) aLambdaS318S0300000_44.l0;
        LivePreviewCommonMannorWidget livePreviewCommonMannorWidget = (LivePreviewCommonMannorWidget) aLambdaS318S0300000_44.l2;
        Aweme aweme = livePreviewCommonMannorWidget.q;
        Fragment lifecycleOwner = livePreviewCommonMannorWidget.Kh().getLifecycleOwner();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C19EJ c19ejLIZ = C19EK.LIZ();
        c19ejLIZ.LIZ = "draw_ad";
        c19ejLIZ.LJFF = "live_card_show";
        c19ejLIZ.LJFF("card");
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            logExtra = awemeRawAdLIZIZ2.getLogExtra();
        } else {
            logExtra = null;
        }
        c19ejLIZ.LIZLLL(logExtra);
        c19ejLIZ.LIZ(C215122190r.LIZIZ(aweme));
        c19ejLIZ.LJI = ProfileManager.VERSION;
        c19ejLIZ.LJII();
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow", null);
        c19818112ZcLJ.LIZLLL("card", "refer");
        c19818112ZcLJ.LIZ(C215122190r.LIZ(aweme));
        c19818112ZcLJ.LIZ(C215122190r.LIZJ(componentData));
        c19818112ZcLJ.LIZJ(Long.valueOf(SystemClock.elapsedRealtime() - C215122190r.LIZ), "card_show_duration");
        C1673830tYA c1673830tYALIZ = C1572980qvV.LIZ(lifecycleOwner);
        if (c1673830tYALIZ != null) {
            c146d = (C146D) c1673830tYALIZ.getValue();
        } else {
            c146d = null;
        }
        c19818112ZcLJ.LIZJ(Boolean.valueOf(MannorSlideBackExperiment.LIZ(c146d)), "is_scroll_back");
        C1673830tYA c1673830tYALIZ2 = C1572980qvV.LIZ(lifecycleOwner);
        if (c1673830tYALIZ2 != null) {
            c146d2 = (C146D) c1673830tYALIZ2.getValue();
        }
        c19818112ZcLJ.LIZJ(Boolean.valueOf(AdComponentDirectShowExperiment.LIZ(c146d2, true)), "is_direct_show");
        c19818112ZcLJ.LJIIIZ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS318S0300000_44 r15) {
        /*
            java.lang.Object r5 = r15.l0
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Object r6 = r15.l1
            androidx.fragment.app.Fragment r6 = (androidx.fragment.app.Fragment) r6
            java.lang.Object r0 = r15.l2
            X.18hF r0 = (X.C21394218hF) r0
            X.146D r0 = r0.a
            android.view.View r2 = r0.getRootView()
            java.lang.Object r0 = r15.l2
            X.18hF r0 = (X.C21394218hF) r0
            X.146D r0 = r0.a
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.getAweme()
            boolean r0 = X.C21393418h7.LIZJ(r3)
            r14 = 0
            if (r0 == 0) goto L96
            X.18jR r4 = new X.18jR
            if (r2 == 0) goto L93
            r0 = 2131363027(0x7f0a04d3, float:1.8345851E38)
            android.view.View r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.view.ViewStub r7 = (android.view.ViewStub) r7
            r0 = 2131399119(0x7f0a91cf, float:1.8419054E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            if (r1 == 0) goto L94
            r0 = 2131365289(0x7f0a0da9, float:1.835044E38)
            android.view.View r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
        L40:
            com.ss.android.ugc.aweme.feed.model.SummerCharge r0 = X.C21393418h7.LIZ(r3)
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.feed.model.SummerChargeCardInfo r9 = r0.getChargeCardInfo()
        L4a:
            com.ss.android.ugc.aweme.feed.model.SummerCharge r0 = X.C21393418h7.LIZ(r3)
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.feed.model.PreloadResources r0 = r0.getPreloadResources()
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getAlphaVideoUrl()
            if (r0 == 0) goto L8f
            java.util.List r10 = r0.getUrlList()
        L60:
            boolean r11 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJ(r3)
            if (r3 == 0) goto L8d
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo r0 = r0.getSplashInfo()
            if (r0 == 0) goto L8d
            boolean r1 = r0.isShown()
            r0 = 1
            if (r1 != r0) goto L8d
            r12 = 1
        L7a:
            boolean r13 = X.C21393418h7.LIZIZ(r3)
            if (r3 == 0) goto L84
            X.0qvP r14 = X.C1567480qmd.LIZ(r3)
        L84:
            X.18hE r15 = new X.18hE
            r15.<init>(r2, r3)
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r4
        L8d:
            r12 = 0
            goto L7a
        L8f:
            r10 = r14
            goto L60
        L91:
            r9 = r14
            goto L4a
        L93:
            r7 = r14
        L94:
            r8 = r14
            goto L40
        L96:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS318S0300000_44.invoke$3(kotlin.jvm.internal.ALambdaS318S0300000_44):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS318S0300000_44 aLambdaS318S0300000_44) {
        ViewStub viewStub;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        PreloadResources preloadResources;
        LongClickInfo longClickInfo;
        String aid;
        String absolutePath;
        Context context = (Context) aLambdaS318S0300000_44.l0;
        Fragment feedItemFragment = (Fragment) aLambdaS318S0300000_44.l1;
        View rootView = ((C21394218hF) aLambdaS318S0300000_44.l2).a.getRootView();
        Aweme aweme = ((C21394218hF) aLambdaS318S0300000_44.l2).a.getAweme();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        C1572920qvP c1572920qvPLIZ = null;
        if (!C21393418h7.LIZJ(aweme)) {
            return null;
        }
        SummerCharge summerChargeLIZ = C21393418h7.LIZ(aweme);
        if (rootView != null) {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._2t_res_0x7f0a04d4);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4ql_res_0x7f0ac745);
        } else {
            viewStub = null;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (summerChargeLIZ != null) {
            preloadResources = summerChargeLIZ.getPreloadResources();
            longClickInfo = summerChargeLIZ.getLongClickInfo();
        } else {
            preloadResources = null;
            longClickInfo = null;
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (CommonAdDataBaseUtils.LJJJ(aweme)) {
            absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
            Intrinsics.checkNotNull(absolutePath);
        } else {
            absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath();
            Intrinsics.checkNotNull(absolutePath);
        }
        boolean zLIZIZ = C21393418h7.LIZIZ(aweme);
        if (aweme != null) {
            c1572920qvPLIZ = C1567480qmd.LIZ(aweme);
        }
        return new C21407918jS(context, feedItemFragment, viewStub, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, preloadResources, longClickInfo, aid, absolutePath, zLIZIZ, c1572920qvPLIZ, new C21394118hE(rootView, aweme));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS318S0300000_44 aLambdaS318S0300000_44) throws Resources.NotFoundException {
        if (((FollowStatus) aLambdaS318S0300000_44.l0).getFollowStatus() != 1 && ((FollowStatus) aLambdaS318S0300000_44.l0).getFollowStatus() != 2) {
            ButtonAdBottomLabelView buttonAdBottomLabelView = ((NativeButtonComponent) aLambdaS318S0300000_44.l2).C;
            if (buttonAdBottomLabelView != null) {
                buttonAdBottomLabelView.LJIIZILJ(((C146D) aLambdaS318S0300000_44.l1).getContext().getString(R.string.__res_0x7f11027c));
            }
            ButtonAdBottomLabelView buttonAdBottomLabelView2 = ((NativeButtonComponent) aLambdaS318S0300000_44.l2).C;
            if (buttonAdBottomLabelView2 != null) {
                buttonAdBottomLabelView2.LJFF(10);
            }
            ButtonAdBottomLabelView buttonAdBottomLabelView3 = ((NativeButtonComponent) aLambdaS318S0300000_44.l2).C;
            if (buttonAdBottomLabelView3 != null) {
                buttonAdBottomLabelView3.setVisibility(0);
            }
            ButtonAdBottomLabelView buttonAdBottomLabelView4 = ((NativeButtonComponent) aLambdaS318S0300000_44.l2).C;
            if (buttonAdBottomLabelView4 != null) {
                buttonAdBottomLabelView4.LJIJJLI(1);
            }
        } else {
            ButtonAdBottomLabelView buttonAdBottomLabelView5 = ((NativeButtonComponent) aLambdaS318S0300000_44.l2).C;
            if (buttonAdBottomLabelView5 != null) {
                buttonAdBottomLabelView5.LJIIZILJ(((C146D) aLambdaS318S0300000_44.l1).getContext().getString(R.string.__res_0x7f11027d));
            }
            ButtonAdBottomLabelView buttonAdBottomLabelView6 = ((NativeButtonComponent) aLambdaS318S0300000_44.l2).C;
            if (buttonAdBottomLabelView6 != null) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((C146D) aLambdaS318S0300000_44.l1).getContext().getResources(), R.color.__res_0x7f060199);
                ARunnableS47S0101000_44 aRunnableS47S0101000_44 = buttonAdBottomLabelView6.f9133t;
                if (aRunnableS47S0101000_44 != null) {
                    TimonTransmit.android_view_View_removeCallbacks(buttonAdBottomLabelView6, aRunnableS47S0101000_44);
                }
                if (buttonAdBottomLabelView6.f9133t == null) {
                    buttonAdBottomLabelView6.f9133t = new ARunnableS47S0101000_44(buttonAdBottomLabelView6, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 0);
                }
                TimonTransmit.android_view_View_postDelayed(buttonAdBottomLabelView6, buttonAdBottomLabelView6.f9133t, 10);
            }
            ButtonAdBottomLabelView buttonAdBottomLabelView7 = ((NativeButtonComponent) aLambdaS318S0300000_44.l2).C;
            if (buttonAdBottomLabelView7 != null && !AwemeRawAdExtensions.LJIIJ(buttonAdBottomLabelView7.r) && buttonAdBottomLabelView7.C) {
                ARunnableS380S0100000_44 aRunnableS380S0100000_44 = buttonAdBottomLabelView7.p;
                if (aRunnableS380S0100000_44 != null) {
                    TimonTransmit.android_view_View_removeCallbacks(buttonAdBottomLabelView7, aRunnableS380S0100000_44);
                }
                if (buttonAdBottomLabelView7.p == null) {
                    buttonAdBottomLabelView7.p = new ARunnableS380S0100000_44(buttonAdBottomLabelView7, 40);
                }
                TimonTransmit.android_view_View_postDelayed(buttonAdBottomLabelView7, buttonAdBottomLabelView7.p, 1 * 1000);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.196P] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.1970] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS318S0300000_44 aLambdaS318S0300000_44) throws Resources.NotFoundException {
        View view;
        View view2;
        View view3;
        if (((FollowStatus) aLambdaS318S0300000_44.l0).getFollowStatus() != 1 && ((FollowStatus) aLambdaS318S0300000_44.l0).getFollowStatus() != 2) {
            C196I c196i = ((C196H) aLambdaS318S0300000_44.l2).C;
            if (c196i != null) {
                c196i.LJIILL("立即关注");
            }
            C196I c196i2 = ((C196H) aLambdaS318S0300000_44.l2).C;
            if (c196i2 != null) {
                c196i2.LIZLLL(10);
            }
            C196I c196i3 = ((C196H) aLambdaS318S0300000_44.l2).C;
            if (c196i3 != null && (view3 = c196i3.LJJIIJ) != null) {
                view3.setVisibility(0);
            }
            C196I c196i4 = ((C196H) aLambdaS318S0300000_44.l2).C;
            if (c196i4 != null) {
                c196i4.LJJ(1);
            }
        } else {
            C196I c196i5 = ((C196H) aLambdaS318S0300000_44.l2).C;
            if (c196i5 != null) {
                c196i5.LJIILL("已关注");
            }
            final C196I c196i6 = ((C196H) aLambdaS318S0300000_44.l2).C;
            if (c196i6 != null) {
                final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((C146D) aLambdaS318S0300000_44.l1).getContext().getResources(), R.color.__res_0x7f060199);
                AnonymousClass1970 anonymousClass1970 = c196i6.LJJI;
                if (anonymousClass1970 != null && (view2 = c196i6.LJJIIJ) != null) {
                    TimonTransmit.android_view_View_removeCallbacks(view2, anonymousClass1970);
                }
                if (c196i6.LJJI == null) {
                    c196i6.LJJI = new Runnable() { // from class: X.1970
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c196i6.LJIIZILJ(1.0f, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 300);
                        }
                    };
                }
                View view4 = c196i6.LJJIIJ;
                if (view4 != null) {
                    TimonTransmit.android_view_View_postDelayed(view4, c196i6.LJJI, 10);
                }
            }
            final C196I c196i7 = ((C196H) aLambdaS318S0300000_44.l2).C;
            if (c196i7 != null && !AwemeRawAdExtensions.LJIIJ(c196i7.LJIILLIIL) && c196i7.LIZLLL) {
                C196P c196p = c196i7.LJIL;
                if (c196p != null && (view = c196i7.LJJIIJ) != null) {
                    TimonTransmit.android_view_View_removeCallbacks(view, c196p);
                }
                if (c196i7.LJIL == null) {
                    c196i7.LJIL = new Runnable() { // from class: X.196P
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws Resources.NotFoundException {
                            int iDip2Px;
                            Resources resources;
                            Context context = c196i7.LJIJJ;
                            if (context != null && (resources = context.getResources()) != null) {
                                iDip2Px = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070306);
                            } else {
                                iDip2Px = 0;
                            }
                            if (!LargeFontModeService.LIZ().isLargeFontMode()) {
                                iDip2Px -= (int) (UIUtils.dip2Px(c196i7.LJIJJ, 5.0f) + 0.5d);
                            }
                            AdShowUtilsServiceImpl.LJI().LIZJ(c196i7.LJJIIJ, iDip2Px, 300, false);
                            C196I c196i8 = c196i7;
                            c196i8.LIZLLL = false;
                            c196i8.LIZJ = false;
                        }
                    };
                }
                View view5 = c196i7.LJJIIJ;
                if (view5 != null) {
                    TimonTransmit.android_view_View_postDelayed(view5, c196i7.LJIL, 1 * 1000);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS318S0300000_44(InterfaceC21506818zP interfaceC21506818zP, LivePreviewCommonMannorWidget livePreviewCommonMannorWidget, ComponentData componentData, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC21506818zP;
        this.l2 = livePreviewCommonMannorWidget;
        this.l0 = componentData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS318S0300000_44(AdLpSecResourceProxy adLpSecResourceProxy, WebView webView, WebResourceRequest webResourceRequest, int i) {
        super(0);
        this.$t = i;
        this.l2 = adLpSecResourceProxy;
        this.l0 = webView;
        this.l1 = webResourceRequest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS318S0300000_44(LiveAdComponentResp liveAdComponentResp, LiveAdComponentResp liveAdComponentResp2, InterfaceC21551019Fp interfaceC21551019Fp, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l2 = liveAdComponentResp;
        this.l0 = liveAdComponentResp2;
        this.l1 = interfaceC21551019Fp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS318S0300000_44(QuickSlideModelController quickSlideModelController, Aweme aweme, C192P c192p, int i) {
        super(0);
        this.$t = i;
        this.l2 = quickSlideModelController;
        this.l0 = aweme;
        this.l1 = c192p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS318S0300000_44(C21539019Az c21539019Az, C191X c191x, C146D c146d, int i) {
        super(0);
        this.$t = i;
        this.l2 = c21539019Az;
        this.l0 = c191x;
        this.l1 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS318S0300000_44(DrawAdUIExtension drawAdUIExtension, Ref.BooleanRef booleanRef, InterfaceC21575019Ov interfaceC21575019Ov, int i) {
        super(0);
        this.$t = i;
        this.l2 = drawAdUIExtension;
        this.l0 = booleanRef;
        this.l1 = interfaceC21575019Ov;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS318S0300000_44(Context context, Fragment fragment, C21394218hF c21394218hF, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = fragment;
        this.l2 = c21394218hF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS318S0300000_44(FollowStatus followStatus, NativeButtonComponent nativeButtonComponent, C146D c146d, int i) {
        super(0);
        this.$t = i;
        this.l0 = followStatus;
        this.l2 = nativeButtonComponent;
        this.l1 = c146d;
    }
}
