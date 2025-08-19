package com.bytedance.ies.ugc.aweme.photos.service;

import X.C0G0D;
import X.C0LOB;
import X.C0VVO;
import X.C1076420e0b;
import X.C1259950imc;
import X.C1297750jla;
import X.C1303190juM;
import X.C14HE;
import X.C1660170tC8;
import X.C1660410tCW;
import X.C1660490tCe;
import X.C1661430tEA;
import X.C1661590tEQ;
import X.C1663150tGw;
import X.C1663270tH8;
import X.C1664510tJ8;
import X.C1664950tJq;
import X.C1664960tJr;
import X.C1664970tJs;
import X.C1664990tJu;
import X.C1665120tK7;
import X.C1667410tNo;
import X.C16EO;
import X.C1887090z68;
import X.C1889150z9S;
import X.C19452010wl;
import X.C21588219Tx;
import X.C21629519e6;
import X.C3253017w;
import X.C415150G9m;
import X.C841830WtW;
import X.C931350aEc;
import X.C962320b2Z;
import X.C997103oM;
import X.InterfaceC1387880m6x;
import X.InterfaceC1656750t6c;
import X.InterfaceC1661570tEO;
import X.InterfaceC1968907gi;
import X.InterfaceC21580919Rc;
import X.InterfaceC21618019cF;
import X.InterfaceC415160G9n;
import X.InterfaceC551390Ld8;
import X.InterfaceC8240033r;
import X.InterfaceC8241033s;
import X.ViewOnLayoutChangeListenerC1071230dsE;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.ab.NoteRemoveExperiment;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.horizon.experiment.SlidesPhotoResizeRatioSetting;
import com.bytedance.ies.ugc.aweme.horizon.feed.uimodule.CommonPhotosModule;
import com.bytedance.ies.ugc.aweme.horizon.feed.uimodule.HorizonPhotosRootModule;
import com.bytedance.ies.ugc.aweme.horizon.mob.PhotosStatistics;
import com.bytedance.ies.ugc.aweme.horizon.photo.SlidesPhotosLoader;
import com.bytedance.ies.ugc.aweme.horizon.viewholder.FeedShareHorizonPhotosViewHolder;
import com.bytedance.ies.ugc.aweme.horizon.viewholder.HorizonPhotosViewHolder;
import com.bytedance.ies.ugc.aweme.photos.ab.ImageAdjustPosMinDescLengthExp;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoPlayFinishMobOpt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosNotesAutoPlayExperiment;
import com.bytedance.ies.ugc.aweme.photos.ab.SlidesFeedAlignAndDescConfigHelper;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.FlowPageActivity;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesActivePlayMob;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils;
import com.bytedance.ies.ugc.aweme.photos.mob.EndMultiPhotoConsumeEvent$Params;
import com.bytedance.ies.ugc.aweme.photos.mob.PhotosPlayMobAssistant;
import com.bytedance.ies.ugc.aweme.photos.mob.PlayFinishObserveParam;
import com.bytedance.ies.ugc.aweme.photos.model.PhotoPreloadAction;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.task.PhotosBootFinishTask;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.ies.ugc.aweme.photos.widget.indicator.dotline.DotLineIndicatorViewImpl;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.bytedance.ies.ugc.aweme.slides.MemoriesBridgeServiceImpl;
import com.bytedance.ies.ugc.aweme.slides.minidetail.widget.AnchorStyleHelper;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.ab.AdImageUnitySettings;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentAsNoteExperiment;
import com.ss.android.ugc.aweme.experiment.CommentResizeLongImageSetting;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.experiment.ABPhotoLaunchUnconsumedCache;
import com.ss.android.ugc.aweme.horizon.experiment.ABPhotosLaunchRequestCache;
import com.ss.android.ugc.aweme.horizon.experiment.PhotoRSMemoryThresholdSettings;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosOptByReviewAB;
import com.ss.android.ugc.aweme.horizon.experiment.PreloadConfig;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesPreloadConfigExperiment;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesSRExperiment;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.setting.CreateImageAlbumNoteFeedExperiment;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.ugc.aweme.CreatorDiagnoseSturct;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class PhotosServiceImpl implements IPhotosService {
    public static volatile PhotosServiceImpl LIZJ;
    public final String LIZ = "PhotosServiceImpl";
    public float LIZIZ;

    public static PhotosServiceImpl LIZJ() {
        if (LIZJ == null) {
            synchronized (PhotosServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new PhotosServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJJLIIL(InterfaceC8241033s interfaceC8241033s) {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJJLZIJ() {
        C1665120tK7.LJIIJ = true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final int getHorizonImageHolderLayoutId() {
        return R.layout.__res_0x7f0d3537;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC415160G9n LJJIJ() {
        return C415150G9m.LJFF;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final ISlidesService LJJJ() {
        return C1660410tCW.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final IVideoConvertPhotoService LJJJJIZL() {
        return C21588219Tx.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC21580919Rc LJJLJ() {
        return new InterfaceC21580919Rc() { // from class: X.0tKa
            public static final LRUCache<String, Float> LIZIZ = new LRUCache<>(5);

            @Override // X.InterfaceC21580919Rc
            public final String LIZIZ(Aweme aweme) {
                return C811920VmN.LIZ(aweme);
            }

            @Override // X.InterfaceC21580919Rc
            public final String LJ(Aweme aweme) {
                return C811920VmN.LIZLLL(aweme);
            }

            @Override // X.InterfaceC21580919Rc
            public final int LIZ(Aweme aweme) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                SlidesFeedAlignAndDescConfigHelper.SingleRule singleRuleLJ = SlidesFeedAlignAndDescConfigHelper.LJ(LJII(aweme));
                if (singleRuleLJ != null && singleRuleLJ.getModifyDesc() && (numValueOf = Integer.valueOf(singleRuleLJ.getCollapseLines())) != null) {
                    return numValueOf.intValue();
                }
                return 4;
            }

            public static float LJII(Aweme aweme) {
                boolean z;
                float f;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<ImageUrlStruct> list = aweme.images;
                String aid = aweme.getAid();
                if (list != null && !list.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z || aid == null) {
                    return 0.75f;
                }
                Float fLIZIZ = LIZIZ.LIZIZ(aid);
                if (fLIZIZ != null) {
                    return fLIZIZ.floatValue();
                }
                Iterator<T> it = list.iterator();
                float f2 = Float.MAX_VALUE;
                while (it.hasNext()) {
                    int i = ((ImageUrlStruct) it.next()).height;
                    if (i == 0) {
                        f = 0.75f;
                    } else {
                        f = r0.width / i;
                    }
                    if (f < f2) {
                        f2 = f;
                    }
                }
                LIZIZ.LIZJ(aid, Float.valueOf(f2));
                return f2;
            }

            @Override // X.InterfaceC21580919Rc
            public final String LJI(Aweme aweme) {
                boolean z;
                List<TextExtraStruct> textExtra;
                Object next;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                String desc = aweme.getDesc();
                if (desc != null && desc.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && (textExtra = aweme.getTextExtra()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : textExtra) {
                        if (obj != null) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((TextExtraStruct) next).getType() == 8) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    TextExtraStruct textExtraStruct = (TextExtraStruct) next;
                    if (textExtraStruct != null) {
                        int length = desc.length();
                        int start = textExtraStruct.getStart();
                        int end = textExtraStruct.getEnd();
                        if (start < 0 || start >= length || end < 0 || end >= length || end - start != 1) {
                            return null;
                        }
                        return StringsKt__StringsKt.replaceRange((CharSequence) desc, start, end, (CharSequence) "\n").toString();
                    }
                }
                return null;
            }

            @Override // X.InterfaceC21580919Rc
            public final int LIZJ(Aweme aweme, String str) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                SlidesFeedAlignAndDescConfigHelper.SingleRule singleRuleLJ = SlidesFeedAlignAndDescConfigHelper.LJ(LJII(aweme));
                if (singleRuleLJ != null && singleRuleLJ.getModifyDesc() && (numValueOf = Integer.valueOf(singleRuleLJ.getOriginalMaxLines())) != null) {
                    return numValueOf.intValue();
                }
                return C19MA.LIZ(aweme, str);
            }

            @Override // X.InterfaceC21580919Rc
            public final boolean LIZLLL(Aweme aweme, FeedParam feedParam) {
                String aid;
                if (aweme == null || !C21629519e6.LJJJIL(aweme)) {
                    return false;
                }
                String eventType = null;
                if (feedParam != null) {
                    aid = feedParam.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, aweme.getAid()) && PhotosOptByReviewAB.LIZ().getDescLineOpt()) {
                    return false;
                }
                PhotosService photosService = PhotosService.LIZIZ;
                if (feedParam != null) {
                    eventType = feedParam.getEventType();
                }
                return photosService.LJJIIJ(aweme, eventType);
            }

            @Override // X.InterfaceC21580919Rc
            public final boolean LJFF(Aweme aweme, String str) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (!C21629519e6.LJJJIL(aweme) || !Intrinsics.areEqual(str, "personal_homepage")) {
                    return false;
                }
                String desc = aweme.getDesc();
                FontMode fontMode = null;
                if (desc != null) {
                    numValueOf = Integer.valueOf(desc.length());
                } else {
                    numValueOf = null;
                }
                if (C0G0D.LJI(numValueOf) < ((Number) ImageAdjustPosMinDescLengthExp.LIZ.getValue()).intValue()) {
                    return false;
                }
                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                if (iLargeFontModeServiceLIZ != null) {
                    fontMode = iLargeFontModeServiceLIZ.getFontMode();
                }
                if (fontMode != FontMode.FollowSystem && fontMode != FontMode.StandardFont100) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final int getImageBeatMinPhotoCount() {
        return 1;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC1387880m6x getMemoriesBridgeService() {
        return MemoriesBridgeServiceImpl.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final IPhotosProgressService getPhotosProgressService() {
        return new IPhotosProgressService() { // from class: X.0e0O
            @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
            public final int LIZIZ() {
                return R.layout.__res_0x7f0d27f9;
            }

            @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
            public final int LIZJ() {
                return R.id.gaq;
            }

            @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
            public final int getNotesPhotosProgressLayout() {
                return R.layout.__res_0x7f0d3526;
            }

            @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
            public final boolean checkShowNotesDotLineIndicator(Aweme aweme) {
                return SlidesUtils.LIZIZ(aweme);
            }

            @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
            public final boolean LIZLLL(boolean z) {
                if (!CreateImageAlbumNoteFeedExperiment.getEnable() || z) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
            public final ICustomProgressBar getNotesPhotosProgressBar(ViewGroup container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return C1076260e0L.LIZ(container);
            }

            @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosProgressService
            public final InterfaceC1395540mJJ LIZ(View view, AttributeSet attributeSet) {
                Intrinsics.checkNotNullParameter(view, "view");
                return new DotLineIndicatorViewImpl(view, attributeSet);
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LIZ() {
        return C1664950tJq.LJI();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final ExtendImageHolderAbility LJIIIZ() {
        return new C1663270tH8();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIIJJI() {
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final QIPresenter LJIILLIIL() {
        return new C1076420e0b();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC1968907gi LJIJI() {
        return new InterfaceC1968907gi() { // from class: X.0tK2
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final PreloadConfig LJJIJIIJI() {
        return SlidesPreloadConfigExperiment.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final ExtendImageHolderAbility LJJIJIL() {
        return new C1663150tGw() { // from class: X.0tH9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1663270tH8, com.bytedance.android.horizon.holder.image.ImageHolderAbility
            public final void LJIIIIZZ(LightenImageRequestBuilder builder, int i, HorizonStruct horizonStruct, HorizonParams params) {
                CommonHorizonStruct commonHorizonStruct;
                ImageUrlStruct urlStruct;
                Intrinsics.checkNotNullParameter(builder, "builder");
                Intrinsics.checkNotNullParameter(params, "params");
                super.LJIIIIZZ(builder, i, horizonStruct, params);
                AbstractC1660530tCi abstractC1660530tCi = null;
                if ((horizonStruct instanceof CommonHorizonStruct) && (commonHorizonStruct = (CommonHorizonStruct) horizonStruct) != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null) {
                    if (((Number) CommentResizeLongImageSetting.LIZ.getValue()).intValue() > 0) {
                        InterfaceC1659940tBl interfaceC1659940tBlLIZ = params.LIZ("is_hotspot_resize");
                        if (interfaceC1659940tBlLIZ instanceof C1660540tCj) {
                            abstractC1660530tCi = (AbstractC1660530tCi) interfaceC1659940tBlLIZ;
                        }
                        if ((abstractC1660530tCi != null && ((Boolean) abstractC1660530tCi.LIZ).booleanValue()) || (C214600lR.LIZ == 1 && urlStruct.height > urlStruct.width * 3.0f)) {
                            int i2 = urlStruct.width;
                            int i3 = urlStruct.height;
                            float f = C142500Zo.LIZ;
                            builder.LJIIJ = i2;
                            builder.LJIIJJI = i3;
                            builder.LJIIL = ((Number) r5.getValue()).intValue() * 5.0f * f;
                            if (f > 1.0f) {
                                builder.bitmapConfig(Bitmap.Config.RGB_565);
                            }
                        }
                    }
                }
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC551390Ld8 LJJJJ() {
        return new C841830WtW();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJLI() {
        return C1665120tK7.LJIIIZ.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final LegoTask LJJLIIIIJ() {
        return new PhotosBootFinishTask();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final ExtendImageHolderAbility getFeedImageHolderAbility() {
        return new C1663150tGw();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final int getSingleImageMaxBeatDuration() {
        return C1664990tJu.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final int getSingleImageMinBeatDuration() {
        return C1664990tJu.LIZIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final List<C0LOB> LJJI() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C1297750jla());
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIZ() {
        return ((Boolean) PhotoPlayFinishMobOpt.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJJI() {
        if (!LJIIJJI() && !LJJLIIIJJI()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJLIIIJ() {
        return ((C962320b2Z) AdImageUnitySettings.LIZIZ.getValue()).LIZIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final float LJJJJLL() {
        Lazy lazy = SlidesPhotoResizeRatioSetting.LIZ;
        if (((Number) lazy.getValue()).floatValue() > 0.0f) {
            return ((Number) lazy.getValue()).floatValue();
        }
        return 0.5625f;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJLIIIJJI() {
        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
        if (iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldType() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIIZI() {
        if (!LJJJI()) {
            return false;
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        duxWindowAdaptManager.getClass();
        AvailableWindowSize availableWindowSizeLJII = DuxWindowAdaptManager.LJII(currentActivity);
        if (availableWindowSizeLJII.LIZLLL * 0.75f > availableWindowSizeLJII.LIZJ) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJJJI() throws Throwable {
        if (C1259950imc.LJJIIZI) {
            return;
        }
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (!c1259950imc.LJIIJ("photo_feed_total") || !c1259950imc.LJIIJ("feed_total")) {
            return;
        }
        c1259950imc.LJ(System.currentTimeMillis() - c1259950imc.LJIIIIZZ, "photo_and_music_feed_total");
        c1259950imc.LJIILIIL();
        C1259950imc.LJJIIZI = true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJII() {
        Object objLIZ;
        if (!SlidesSRExperiment.LIZ()) {
            return true;
        }
        float maxSizeHardCap = C1889150z9S.getMaxSizeHardCap();
        float usedBytes = C1889150z9S.getUsedBytes();
        if (usedBytes > maxSizeHardCap || maxSizeHardCap <= 0.0f || usedBytes <= 0.0f) {
            return true;
        }
        try {
            objLIZ = C1887090z68.LIZ(C1887090z68.LJIILJJIL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.sli.ut.sli5", "isenaphsup2res10", "java/lang/Exception", ProfileManager.VERSION);
            objLIZ = null;
        }
        if (SlidesSRExperiment.LIZ() && usedBytes / maxSizeHardCap < ((Number) PhotoRSMemoryThresholdSettings.LIZ.getValue()).floatValue() && objLIZ != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LIZIZ(boolean z) {
        C1665120tK7.LJIIJJI = z;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJ(float f) {
        this.LIZIZ = f;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final long LJIIJ(Aweme aweme) {
        return C1664950tJq.LIZLLL(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIIL(Aweme aweme) {
        return C1664950tJq.LJII(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIL(Aweme aweme) {
        return C1664970tJs.LIZ(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC21618019cF LJJJJZ(FragmentActivity fragmentActivity) {
        return C931350aEc.LIZ(fragmentActivity);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final IFeedSlidesPhotosVM getFeedSlidesPhotosVM(Fragment fragment) {
        return C1303190juM.LIZ(fragment);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean needFillProgressBarDirectly(Aweme aweme) {
        return C1664950tJq.LJIIIZ(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJFF(float f) {
        if (LJJIIZI() && f < this.LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC8241033s LJI(InterfaceC8240033r interfaceC8240033r) {
        if (interfaceC8240033r != null && (interfaceC8240033r instanceof VideoViewHolderProducerParams)) {
            return new HorizonPhotosViewHolder((VideoViewHolderProducerParams) interfaceC8240033r);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC8241033s LJII(InterfaceC8240033r interfaceC8240033r) {
        if (interfaceC8240033r != null && (interfaceC8240033r instanceof VideoViewHolderProducerParams)) {
            return new FeedShareHorizonPhotosViewHolder((VideoViewHolderProducerParams) interfaceC8240033r);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final QUIModule LJIILL(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return new CommonPhotosModule(R.id.yk4, rootView, true);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final List<PublishCallback> LJJIJLIJ(PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJJLL(Context context) {
        if (context == null) {
            return false;
        }
        return C0VVO.LIZ(context) instanceof FlowPageActivity;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final Function0<Unit> LJJLIIIJLJLI(PlayFinishObserveParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return PhotosPlayMobAssistant.Companion.LIZ(param);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final QUIModule getSlidesRootModule(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return new HorizonPhotosRootModule(rootView, null);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void logEndMultiPhotoConsume(EndMultiPhotoConsumeEvent$Params params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PhotosStatistics.LIZ(params);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIIZ(String str) {
        if (str == null) {
            return false;
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.bytedance.ies.ugc.aweme.horizon.viewholder.config.HorizonPhotosViewHolderConfig", "com.bytedance.ies.ugc.aweme.horizon.viewholder.config.HorizonStickerPhotosViewHolderConfig", "com.bytedance.ies.ugc.aweme.horizon.viewholder.config.HorizonSlidesViewHolderConfig"}).contains(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final Map<String, String> LIZLLL(Aweme aweme) {
        List<ImageUrlStruct> list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (aweme != null && (list = aweme.images) != null && !list.isEmpty() && aweme.getAid() != null && !aweme.isAd() && !aweme.isStory()) {
            linkedHashMap.put("pic_ratio", AwemeUtilKt.LJI(aweme));
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIIZILJ(Aweme aweme) {
        if (!C21629519e6.LJJJIL(aweme) || aweme.isMixAweme() || aweme.isAd() || aweme.isStory() || C21629519e6.LJJJJ(aweme)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIJIIJIL(Aweme aweme) {
        if (aweme == null || aweme.isAd() || C21629519e6.LJJJJJ(aweme) || C21629519e6.LJJIJIIJIL(aweme)) {
            return false;
        }
        C1660410tCW.LIZ.getClass();
        if (C1660490tCe.LJIIJJI(aweme)) {
            return false;
        }
        return C21629519e6.LJJJJI(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC1656750t6c LJJJJZI(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1664510tJ8 c1664510tJ8 = new C1664510tJ8(context, null, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        layoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        container.addView(c1664510tJ8, layoutParams);
        return c1664510tJ8;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJJZ(Aweme aweme) {
        Boolean boolValueOf;
        if (CreateImageAlbumNoteFeedExperiment.getEnable() && !NoteRemoveExperiment.LIZ()) {
            if (aweme != null) {
                boolValueOf = Boolean.valueOf(AwemeUtilKt.isFromNotes(aweme));
            } else {
                boolValueOf = null;
            }
            if (!C0G0D.LIZLLL(boolValueOf)) {
                if (C21629519e6.LJJIIZ(aweme) && PoiCommentAsNoteExperiment.DotType.LIZ()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIJJ(Aweme aweme) {
        List listLJFF;
        String aid;
        if (!C21629519e6.LJJJIL(aweme) || (listLJFF = HorizonPhotoUrlSelector.LJFF(aweme)) == null) {
            return false;
        }
        int size = listLJFF.size();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJFF) {
            List<String> list = ((ImageUrlStruct) obj).urlList;
            if (list == null || list.isEmpty()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() != size) {
            return false;
        }
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" invalid slides data ");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        CrashlyticsWrapper.logExcludePoorDevice(str, StringBuilderCache.release(sb));
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJJJL(Aweme aweme) {
        AwemeStatistics statistics;
        CreatorDiagnoseSturct creatorDiagnoseSturct;
        if (aweme != null && C1667410tNo.LJFF(aweme) && !PrivacyPermissionService.LIZIZ.LIZ(aweme) && (statistics = aweme.getStatistics()) != null && statistics.getPlayCount() > 0 && aweme.personalPageBottonDiagnoseStyle > 0 && (creatorDiagnoseSturct = aweme.creatorDiagnose) != null && !TextUtils.isEmpty(creatorDiagnoseSturct.getOutsideDesc())) {
            if (creatorDiagnoseSturct.getDiagnoseType() == 2 || creatorDiagnoseSturct.getDiagnoseType() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final int LJJLIL(Aweme aweme) {
        Boolean boolValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isOpenLandingPageSheet()) {
            return R.drawable.__res_0x7f084bc4;
        }
        if (CreateImageAlbumNoteFeedExperiment.getEnable() && aweme != null && AwemeUtilKt.isFromNotes(aweme)) {
            return R.drawable.__res_0x7f084bc3;
        }
        if (!C1660490tCe.LJ(aweme) && !C21629519e6.LJJJJZI(aweme)) {
            if (C3253017w.LIZ) {
                Boolean boolValueOf2 = null;
                if (aweme != null) {
                    boolValueOf = Boolean.valueOf(AwemeUtilKt.LJIIL(aweme));
                } else {
                    boolValueOf = null;
                }
                if (!C0G0D.LIZLLL(boolValueOf)) {
                    if (aweme != null) {
                        boolValueOf2 = Boolean.valueOf(aweme.isOriginText);
                    }
                    if (C0G0D.LIZLLL(boolValueOf2)) {
                        return R.drawable.__res_0x7f085bf9;
                    }
                } else {
                    return R.drawable.__res_0x7f085bf9;
                }
            }
            return R.drawable.__res_0x7f084bc3;
        }
        return R.drawable.__res_0x7f08156c;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x018e  */
    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.ugc.aweme.PhotoModel> LJJL(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.service.PhotosServiceImpl.LJJL(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.List");
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIJ(Aweme aweme, boolean z) {
        return C1664950tJq.LJIIIIZZ(aweme, z);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final Integer getReadCount(Aweme aweme, String str) {
        return SlidesUtils.LIZLLL(aweme, str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final long getSlidesPhotoScrollAnimationDuration(Aweme aweme, long j) {
        return C1664950tJq.LJ(j, aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJIII(C1661430tEA params, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        PhotosStatistics.LIZIZ(params, map);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final String LJIILIIL(int i, Aweme aweme) {
        if (C1660490tCe.LJIIL(aweme, i)) {
            return "内容暂时无法下载";
        }
        return SettingsManager.getInstance().getStringValue("slides_pinch_view_download_toast", "图片暂时无法下载");
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIJJLI(Aweme aweme, boolean z) {
        if (!C21629519e6.LJJJIL(aweme)) {
            return false;
        }
        if (!z && !C21629519e6.LJJJLIIL(aweme) && !LJIIL(aweme)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJIIJZLJL(Context context, Aweme aweme) {
        if (context == null) {
            return;
        }
        if (C1664950tJq.LJI() || C21629519e6.LJJJLIIL(aweme)) {
            SlidesPhotosLoader slidesPhotosLoader = SlidesPhotosLoader.LIZ;
            PhotoPreloadAction photoPreloadAction = PhotoPreloadAction.DEFAULT;
            slidesPhotosLoader.getClass();
            SlidesPhotosLoader.LIZLLL(0, 1, aweme, context, photoPreloadAction);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJLIIIJJIZ(String str, Function2<? super String, ? super String, Unit> append) {
        String str2;
        Intrinsics.checkNotNullParameter(append, "append");
        if (Intrinsics.areEqual("graphic_minidetail", str)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        append.invoke("is_graphic_minidetail", str2);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJIFFI(Aweme aweme, String str) {
        if (aweme == null || !C21629519e6.LJJJIL(aweme)) {
            return;
        }
        if (!ABPhotoLaunchUnconsumedCache.LIZ().getEnable() && !ABPhotosLaunchRequestCache.LIZ().getEnable()) {
            return;
        }
        aweme.putOtherParams("photo_provider_data_channel", str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIJL(View view, Aweme aweme) {
        ImageView imageView;
        if (view instanceof ImageView) {
            imageView = (ImageView) view;
        } else {
            imageView = null;
        }
        if (imageView == null) {
            return false;
        }
        if (C1660490tCe.LJIIJJI(aweme) && !C1660490tCe.LJ(aweme)) {
            return false;
        }
        imageView.setImageResource(LJJLIL(aweme));
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJJJJL(Aweme aweme, CommonHorizonConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.configProvider(new ALambdaS917S0100000_33(this, 124));
        if (C21629519e6.LJJJJZI(aweme)) {
            config.LIZ = true;
            config.LIZLLL = false;
        } else if (C1660490tCe.LJII(aweme)) {
            config.LIZ = false;
            config.LIZLLL = true;
        } else {
            config.LIZ = false;
            config.LIZLLL = false;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJLIIIJILLIZJL(String fromType, boolean z) {
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        if (z && C1665120tK7.LJIIJ) {
            return;
        }
        if (C1665120tK7.LJIIJJI && Intrinsics.areEqual(fromType, "focus")) {
            return;
        }
        if (!z && Intrinsics.areEqual("touch_event", fromType) && Intrinsics.areEqual(C1665120tK7.LJIIIZ.LIZIZ, "focus")) {
            return;
        }
        C1665120tK7.LJIIJ = false;
        C1664960tJr c1664960tJr = C1665120tK7.LJIIIZ;
        c1664960tJr.LIZ = z;
        c1664960tJr.LIZIZ = fromType;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LJJJJLI(androidx.fragment.app.FragmentActivity r7, com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            if (r8 == 0) goto L3e
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r8.images
            if (r0 == 0) goto L3e
            int r0 = r0.size()
            if (r0 <= 0) goto L3e
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r8.images
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.Iterator r4 = r0.iterator()
            r3 = 0
        L1c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r2 = r4.next()
            com.ss.ugc.aweme.ImageUrlStruct r2 = (com.ss.ugc.aweme.ImageUrlStruct) r2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r0 = r2.width
            int r1 = r2.height
            int r0 = r0 * r1
            if (r0 == 0) goto L1c
            int r0 = com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils.LIZJ(r7)
            int r1 = r1 * r0
            int r0 = r2.width
            int r1 = r1 / r0
            if (r1 <= r3) goto L1c
            r3 = r1
            goto L1c
        L3e:
            int r0 = com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils.LIZJ(r7)
            float r4 = (float) r0
            int r0 = X.C1665800tLD.LIZIZ
            float r0 = (float) r0
            float r4 = r4 * r0
            int r0 = X.C1665800tLD.LIZ
            float r0 = (float) r0
            goto L7a
        L4b:
            float r4 = (float) r3
            int r0 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r0 == 0) goto L3e
            int r0 = com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils.LIZJ(r7)
            float r1 = (float) r0
            int r0 = X.C1665800tLD.LIZIZ
            float r0 = (float) r0
            float r1 = r1 * r0
            int r0 = X.C1665800tLD.LIZ
            float r0 = (float) r0
            float r1 = r1 / r0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 > 0) goto L3e
            int r0 = com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils.LIZJ(r7)
            float r3 = (float) r0
            int r2 = X.C1665800tLD.LIZLLL
            float r0 = (float) r2
            float r3 = r3 * r0
            int r1 = X.C1665800tLD.LIZJ
            float r0 = (float) r1
            float r3 = r3 / r0
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r0 >= 0) goto L7b
            int r0 = com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils.LIZJ(r7)
            float r4 = (float) r0
            float r0 = (float) r2
            float r4 = r4 * r0
            float r0 = (float) r1
        L7a:
            float r4 = r4 / r0
        L7b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.service.PhotosServiceImpl.LJJJJLI(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.feed.model.Aweme):float");
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJIIJ(Aweme aweme, String str) {
        String desc;
        Integer numValueOf;
        if (!LargeFontModeService.LIZ().isLargeFontMode() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && aweme != null && !aweme.isStory() && !aweme.isAd() && !C1660490tCe.LJII(aweme) && !C16EO.LJJJI(str) && !TextUtils.equals("homepage_square", str) && !TextUtils.equals(str, "inside_flashback") && !TextUtils.equals(str, "xtab_homepage_video") && !TextUtils.equals(str, "order_center_video") && (desc = aweme.getDesc()) != null && desc.length() != 0 && ((SlidesFeedAlignAndDescConfigHelper.AlignAndDescConfig) SlidesFeedAlignAndDescConfigHelper.LIZIZ.getValue()).getEnable() && (!C1667410tNo.LJFF(aweme) || !C19452010wl.LIZIZ.LIZLLL().LIZLLL(str))) {
            String desc2 = aweme.getDesc();
            if (desc2 != null) {
                numValueOf = Integer.valueOf(desc2.length());
            } else {
                numValueOf = null;
            }
            if (C0G0D.LJI(numValueOf) > ((Number) ImageAdjustPosMinDescLengthExp.LIZ.getValue()).intValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJLIIIJLLLLLLLZ(View view, Integer num) {
        ViewOnLayoutChangeListenerC1071230dsE viewOnLayoutChangeListenerC1071230dsE;
        int i;
        ViewOnLayoutChangeListenerC1071230dsE viewOnLayoutChangeListenerC1071230dsE2 = AnchorStyleHelper.LIZ;
        if (view != null) {
            if (num != null && 4 == num.intValue()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t5__res_0x7f0a8427);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(null);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m9u);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    int iLJJIJIIJI = LargeFontStyleHelper.Attr.LJJIJIIJI(context);
                    ViewUtilsKt.LJIIJJI(iLJJIJIIJI, iLJJIJIIJI, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                }
                AnchorStyleHelper.LIZ(view, R.id.f_b_res_0x7f0a2ce6);
                AnchorStyleHelper.LIZ(view, R.id.f_9_res_0x7f0a2ce0);
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.t_m_res_0x7f0a8525), Integer.valueOf(R.id.pzr), Integer.valueOf(R.id._3p9_res_0x7f0ac0eb)});
                if (TiktokSkinHelper.isNightMode()) {
                    i = R.color.__res_0x7f060096;
                } else {
                    i = R.color.__res_0x7f060187;
                }
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                AnchorStyleHelper.LIZIZ(view, listListOf, i, true, Integer.valueOf(LargeFontStyleHelper.Attr.LJJIJIIJIL(context2)));
                view.removeOnLayoutChangeListener(AnchorStyleHelper.LIZ);
                view.removeOnLayoutChangeListener(AnchorStyleHelper.LIZIZ);
                view.addOnLayoutChangeListener(AnchorStyleHelper.LIZLLL);
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t5__res_0x7f0a8427);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f084bae);
            }
            AnchorStyleHelper.LIZ(view, R.id.f_b_res_0x7f0a2ce6);
            AnchorStyleHelper.LIZ(view, R.id.f_9_res_0x7f0a2ce0);
            List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.t_m_res_0x7f0a8525), Integer.valueOf(R.id.pzr), Integer.valueOf(R.id._3p9_res_0x7f0ac0eb)});
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            AnchorStyleHelper.LIZIZ(view, listListOf2, R.color.TextSecondary, true, LargeFontStyleHelper.Attr.LJJIFFI(context3));
            String strLIZJ = AnchorStyleHelper.LIZJ(num);
            if (strLIZJ != null && strLIZJ.length() != 0) {
                viewOnLayoutChangeListenerC1071230dsE = AnchorStyleHelper.LIZ;
            } else {
                viewOnLayoutChangeListenerC1071230dsE = AnchorStyleHelper.LIZIZ;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m9u);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.removeOnLayoutChangeListener(AnchorStyleHelper.LIZ);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.removeOnLayoutChangeListener(AnchorStyleHelper.LIZIZ);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.addOnLayoutChangeListener(viewOnLayoutChangeListenerC1071230dsE);
            }
            view.addOnLayoutChangeListener(AnchorStyleHelper.LIZLLL);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJJJJ(Context context, Aweme aweme, PhotoPreloadAction preloadAction) {
        Intrinsics.checkNotNullParameter(preloadAction, "preloadAction");
        if (context == null) {
            return;
        }
        if (C1664950tJq.LJI() || C21629519e6.LJJJLIIL(aweme)) {
            SlidesPhotosLoader slidesPhotosLoader = SlidesPhotosLoader.LIZ;
            SlidesPhotosLoader.LIZLLL(0, 1, aweme, context, preloadAction);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d5 A[PHI: r4
      0x00d5: PHI (r4v11 java.lang.String) = (r4v6 java.lang.String), (r4v4 java.lang.String), (r4v2 java.lang.String) binds: [B:47:0x00b3, B:35:0x008e, B:20:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.base.model.UrlModel LJJLIIIJL(java.lang.Integer r9, com.ss.android.ugc.aweme.base.model.UrlModel r10, com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.service.PhotosServiceImpl.LJJLIIIJL(java.lang.Integer, com.ss.android.ugc.aweme.base.model.UrlModel, com.ss.android.ugc.aweme.feed.model.Aweme):com.ss.android.ugc.aweme.base.model.UrlModel");
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJJLIIJ(int i, int i2, Aweme aweme, Context context) {
        SlidesPhotosLoader slidesPhotosLoader = SlidesPhotosLoader.LIZ;
        SlidesPhotosLoader.LJIIIIZZ(i, i2, aweme, context);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJIILJJIL(int i, int i2, Aweme aweme, Context context) {
        SlidesPhotosLoader slidesPhotosLoader = SlidesPhotosLoader.LIZ;
        PhotoPreloadAction photoPreloadAction = PhotoPreloadAction.DEFAULT;
        slidesPhotosLoader.getClass();
        SlidesPhotosLoader.LIZLLL(i, i2, aweme, context, photoPreloadAction);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final float LJ(FragmentActivity context, Aweme aweme, View view, boolean z) {
        float fLJJJJLI;
        Intrinsics.checkNotNullParameter(context, "context");
        if (view == null) {
            return 0.0f;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        if (z) {
            fLJJJJLI = C14HE.LJIIJJI();
        } else {
            fLJJJJLI = ((LJJJJLI(context, aweme) - view.getHeight()) / 2) + C14HE.LJIIJJI();
        }
        return r3[1] - fLJJJJLI;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final InterfaceC1661570tEO LJJJIL(final ViewGroup container, final CommonHorizonParams params, final ICommonHorizonView photosView, final HorizonEnterFrom enterFrom) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(photosView, "photosView");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        int i = C1660170tC8.LIZ[params.LIZIZ().LJJJJJL.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return new HorizonSlidesAbsPlayMob(container, params, photosView, enterFrom) { // from class: X.0tJP
                        @Override // com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob
                        public final void onPause() {
                            LJJI("onPause()");
                        }

                        @Override // com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob
                        public final void LJIL(boolean z) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onStart(reset=");
                            sb.append(z);
                            sb.append(')');
                            LJJIIZ(StringBuilderCache.release(sb), z);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(container, params, photosView, enterFrom);
                            Intrinsics.checkNotNullParameter(container, "container");
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(photosView, "photosView");
                            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        }
                    };
                }
                throw new NoWhenBranchMatchedException();
            }
            return new HorizonSlidesActivePlayMob(container, params, photosView, enterFrom);
        }
        return new C1661590tEQ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final void LJIIIIZZ(CommonHorizonConfig config, Aweme aweme, String str, Fragment fragment, FeedParam feedParam, HorizonEnterFrom horizonEnterFrom) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (aweme != null && str != null && str.length() != 0 && !aweme.isAd() && !aweme.isStory()) {
            if (PhotosNotesAutoPlayExperiment.INSTANCE.getEnable() && AwemeUtilKt.isFromNotes(aweme)) {
                config.LJII = true;
            } else if (CreateImageAlbumNoteFeedExperiment.getEnable() && AwemeUtilKt.isFromNotes(aweme)) {
                config.LJII = false;
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJIL(float f, int i, int i2, int i3, int i4, int i5, View view, HorizonScaleType scaleType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        return SlidesUtils.LJI(view, i, i2, i3, i4, 2, f, scaleType, i5);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosService
    public final boolean LJJLJLI(float f, int i, int i2, int i3, int i4, int i5, View view, HorizonScaleType scaleType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        return SlidesUtils.LJFF(view, i, i2, i3, i4, f, scaleType, 256);
    }
}
