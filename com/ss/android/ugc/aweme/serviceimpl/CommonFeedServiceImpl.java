package com.ss.android.ugc.aweme.serviceimpl;

import X.AbstractC1518490pVc;
import X.C03VX;
import X.C04BV;
import X.C0G0H;
import X.C0V3D;
import X.C1090960eO3;
import X.C1316900kGT;
import X.C1317300kH7;
import X.C1322560kPb;
import X.C1561650qdE;
import X.C1670810tTI;
import X.C1670820tTJ;
import X.C1671020tTd;
import X.C19889912lC;
import X.C21538719Aw;
import X.C21629519e6;
import X.C300630Bje;
import X.C672002d1;
import X.C798540VEb;
import X.C877750YOs;
import X.C888003Sh;
import X.C897803Wb;
import X.C967250bAW;
import X.C967270bAY;
import X.InterfaceC1690550tz8;
import Y.AObjectS27S0301000_19;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.dislike.filter.RecommendFeedFilterHelper;
import com.ss.android.ugc.aweme.experiment.XiaoyiOftenWatchDonationExperiment;
import com.ss.android.ugc.aweme.experiment.XiaoyiRecommendDonationExperiment;
import com.ss.android.ugc.aweme.feed.FeedSlideListenerManager;
import com.ss.android.ugc.aweme.feed.cache.unconsumed.FirstUnreadCacheService;
import com.ss.android.ugc.aweme.feed.cache.unconsumed.UnConsumedFeedCacheService;
import com.ss.android.ugc.aweme.feed.cache.unconsumed.UnConsumedFeedListCacheService;
import com.ss.android.ugc.aweme.feed.cache.xiaoyi.RecommendFeedDonationProvider;
import com.ss.android.ugc.aweme.feed.cache.xiaoyi.follow.OftenWatchDonationProvider;
import com.ss.android.ugc.aweme.feed.feature.SingleFeatureCenter;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.reasonlist.HardAdFeedbackMobHelper;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.fasttimemanager.FeedLifecycleAwareComponent;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.videofrompreference.tag.persistence.PreferenceTagShowPersistence;
import com.ss.android.ugc.aweme.feed.score.RecommendFeedQualityServiceImpl;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2;
import com.ss.android.ugc.aweme.feed.widget.CollectionSuccessSnackBarManager;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class CommonFeedServiceImpl implements ICommonFeedService, ILiveHostOuterService.ILiveJsbProvider {
    public static volatile CommonFeedServiceImpl LIZ;

    public static CommonFeedServiceImpl LJJJI() {
        if (LIZ == null) {
            synchronized (CommonFeedServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommonFeedServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJJIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final CollectionSuccessSnackBarManager LJIIJ() {
        return CollectionSuccessSnackBarManager.a;
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJIIJJI() {
        SingleFeatureCenter singleFeatureCenter = SingleFeatureCenter.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJIIL() {
        FeedEvaluateServiceImpl feedEvaluateServiceImpl = FeedEvaluateServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final C1316900kGT LJIJ() {
        return FeedLifecycleAwareComponent.j;
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJJ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final C967250bAW LJJI() {
        return C967270bAY.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJJIJIL() {
        RecommendFeedFilterHelper recommendFeedFilterHelper = RecommendFeedFilterHelper.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final C888003Sh LIZ() {
        return new C888003Sh();
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final RecommendFeedQualityServiceImpl LIZLLL() {
        return new RecommendFeedQualityServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final C897803Wb LJ() {
        return new C897803Wb();
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final C19889912lC LJIILIIL() {
        return new C19889912lC();
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final MutableLiveData LJIJJ() {
        C1317300kH7.LIZ.getClass();
        return C1317300kH7.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final C672002d1 LJJIJLIJ() {
        return new C672002d1();
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final UnConsumedFeedCacheService LJI() {
        return UnConsumedFeedCacheService.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final UnConsumedFeedListCacheService LJIIIZ() {
        return UnConsumedFeedListCacheService.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final FirstUnreadCacheService LJIILL() {
        return FirstUnreadCacheService.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJJIJIIJI() {
        Keva keva = PreferenceTagShowPersistence.LIZJ;
        PreferenceTagShowPersistence.LIZJ.clear();
        C1322560kPb.LIZJ("清空内容偏好标签展示记录", false);
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void exitGuestMode() {
        EventBusWrapper.post(new Object() { // from class: X.18QP
        });
    }

    public static ICommonFeedService LJJJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommonFeedService.class, false);
        if (serviceFromMap != null) {
            return (ICommonFeedService) serviceFromMap;
        }
        return LJJJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJIILLIIL() {
        Lazy<Keva> lazy = RecommendFeedDonationProvider.LIZLLL;
        if (((Boolean) XiaoyiRecommendDonationExperiment.LIZ.getValue()).booleanValue()) {
            DonationCenterImpl donationCenterImpl = DonationCenterImpl.a;
            DonationCenterImpl.LJFF(new RecommendFeedDonationProvider());
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService.ILiveJsbProvider
    public final List<Class<? extends XBridgeMethod>> LJIJI() {
        return CollectionsKt__CollectionsJVMKt.listOf(ToolsExternalBusinessServiceImpl.LJJJJZI().LJIIIZ().getClass());
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJJII() {
        OftenWatchDonationProvider oftenWatchDonationProvider = OftenWatchDonationProvider.LIZ;
        if (((Boolean) XiaoyiOftenWatchDonationExperiment.LIZ.getValue()).booleanValue()) {
            DonationCenterImpl donationCenterImpl = DonationCenterImpl.a;
            DonationCenterImpl.LJFF(OftenWatchDonationProvider.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final long LJIIIIZZ(Aweme aweme) {
        return C877750YOs.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final float LJIIZILJ(Activity activity) {
        return C300630Bje.LIZJ(activity, "");
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final boolean LJJIJ(Aweme aweme) {
        return C1322560kPb.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final int LJJIZ(Aweme aweme) {
        return C1322560kPb.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LIZJ(Observer<C0V3D> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        NextLiveData<C0V3D> nextLiveData = C798540VEb.LIZ;
        C798540VEb.LIZ.removeObserver(observer);
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJJIII(C0V3D videoState) {
        Intrinsics.checkNotNullParameter(videoState, "videoState");
        NextLiveData<C0V3D> nextLiveData = C798540VEb.LIZ;
        C798540VEb.LIZ.setValue(videoState);
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJJIIJZLJL(C1671020tTd antiAddictionStatus) {
        Intrinsics.checkNotNullParameter(antiAddictionStatus, "antiAddictionStatus");
        C1317300kH7.LIZ.getClass();
        C1317300kH7.LIZIZ.postValue(antiAddictionStatus);
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final boolean LJJIJL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return TagLayout.n.contains(aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJFF(InterfaceC1690550tz8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        FeedSlideListenerManager value = FeedSlideListenerManager.LIZIZ.getValue();
        value.getClass();
        ((CopyOnWriteArrayList) value.LIZ).remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJIL(InterfaceC1690550tz8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        FeedSlideListenerManager value = FeedSlideListenerManager.LIZIZ.getValue();
        value.getClass();
        ((CopyOnWriteArrayList) value.LIZ).add(listener);
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final List<UrlModel> LIZIZ(Aweme aweme) {
        List<ImageUrlStruct> listLJFF;
        if (C21629519e6.LJJJIL(aweme) && (listLJFF = HorizonPhotoUrlSelector.LJFF(aweme)) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
            for (ImageUrlStruct imageUrlStruct : listLJFF) {
                UrlModel urlModel = new UrlModel();
                urlModel.setUri(imageUrlStruct.uri);
                urlModel.setHeight(Integer.valueOf(imageUrlStruct.height));
                urlModel.setWidth(Integer.valueOf(imageUrlStruct.width));
                List<String> list = imageUrlStruct.urlList;
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(list);
                    urlModel.setUrlList(arrayList2);
                }
                arrayList.add(urlModel);
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a2  */
    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object tryGetCurVideoItemParams(androidx.fragment.app.FragmentActivity r4) {
        /*
            r3 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r4 instanceof X.AnonymousClass1463
            r2 = 0
            if (r0 == 0) goto L23
            X.1463 r4 = (X.AnonymousClass1463) r4
            X.07iN r1 = r4.LLIFFJFJJ()
            boolean r0 = r1 instanceof X.InterfaceC19895112m2
            if (r0 == 0) goto L22
            X.12m2 r1 = (X.InterfaceC19895112m2) r1
            if (r1 == 0) goto L22
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r1.getCurFeedViewHolder()
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r2 = r0.getVideoItemParams()
        L22:
            return r2
        L23:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 == 0) goto L22
            X.0M0g r0 = X.AbstractC21647719h2.w
            r0.getClass()
            X.19h2 r0 = X.C565630M0g.LIZ(r4)
            androidx.fragment.app.Fragment r1 = r0.Yk1()
            boolean r0 = r1 instanceof X.InterfaceC2209291BSa
            if (r0 == 0) goto L87
            X.1BSa r1 = (X.InterfaceC2209291BSa) r1
            X.1B2O r1 = r1.u2()
            boolean r0 = r1 instanceof X.C140Z
            if (r0 != 0) goto L4c
            boolean r0 = r1 instanceof X.InterfaceC1146560fpj
            if (r0 == 0) goto L67
            X.0fpj r1 = (X.InterfaceC1146560fpj) r1
            androidx.fragment.app.Fragment r1 = r1.LJJLIL()
        L4c:
            boolean r0 = r1 instanceof X.InterfaceC1146560fpj
            if (r0 == 0) goto L56
            X.0fpj r1 = (X.InterfaceC1146560fpj) r1
            androidx.fragment.app.Fragment r1 = r1.LJJLIL()
        L56:
            boolean r0 = r1 instanceof X.C140Z
            if (r0 == 0) goto L22
            X.140Z r1 = (X.C140Z) r1
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r1.getViewHolder()
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r2 = r0.getVideoItemParams()
            return r2
        L67:
            boolean r0 = r1 instanceof X.InterfaceC1009270cGI
            if (r0 == 0) goto L7c
            X.0cGI r1 = (X.InterfaceC1009270cGI) r1
            androidx.fragment.app.Fragment r1 = r1.getFragment()
            boolean r0 = r1 instanceof X.InterfaceC1146560fpj
            if (r0 == 0) goto L4c
            X.0fpj r1 = (X.InterfaceC1146560fpj) r1
            androidx.fragment.app.Fragment r1 = r1.LJJLIL()
            goto L4c
        L7c:
            boolean r0 = r1 instanceof X.InterfaceC1090940eO1
            if (r0 == 0) goto La2
            X.0eO1 r1 = (X.InterfaceC1090940eO1) r1
            androidx.fragment.app.Fragment r1 = r1.LJJLIL()
            goto L4c
        L87:
            boolean r0 = r1 instanceof X.C1BSX
            if (r0 == 0) goto L92
            X.1BSX r1 = (X.C1BSX) r1
            androidx.fragment.app.Fragment r1 = r1.LIZIZ()
            goto L4c
        L92:
            boolean r0 = r1 instanceof X.C1BXO
            if (r0 == 0) goto L9d
            X.1BXO r1 = (X.C1BXO) r1
            androidx.fragment.app.Fragment r1 = r1.LLILII()
            goto L4c
        L9d:
            boolean r0 = r1 instanceof X.C140Z
            if (r0 == 0) goto La2
            goto L4c
        La2:
            r1 = r2
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl.tryGetCurVideoItemParams(androidx.fragment.app.FragmentActivity):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJIILJJIL(FragmentActivity fragmentActivity, AObjectS27S0301000_19 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C798540VEb.LIZ(fragmentActivity, observer, false);
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJJIJIIJIL(Context context, LongPressDialogConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        OptionsDialogV2.Companion.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1090960eO3.LIZIZ(context, config));
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final boolean LJJIIJ(FragmentActivity activity, String aid, String enterFrom) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1670820tTJ.LIZ.getClass();
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(aid);
        if (awemeById == null || !awemeById.isAd() || awemeById.isLive()) {
            return false;
        }
        AutoNextViewModel.e.getClass();
        AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(activity);
        if (autoNextViewModelLIZ == null) {
            return false;
        }
        return autoNextViewModelLIZ.Zk1();
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final CharSequence LJJIFFI(CharSequence desc, Aweme aweme, Context context, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        String whiteBgColor;
        String whiteTextColor;
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        C21538719Aw.LIZ.getClass();
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        CharSequence charSequence = desc;
        if (awemeRawAdLIZIZ != null) {
            AwemeTextLabelModel commentLinkLabel = awemeRawAdLIZIZ.getCommentLinkLabel();
            charSequence = desc;
            if (commentLinkLabel != null) {
                String labelName = commentLinkLabel.getLabelName();
                charSequence = desc;
                if (labelName != null) {
                    charSequence = desc;
                    if (labelName.length() != 0) {
                        boolean zEndsWith$default = StringsKt__StringsKt.endsWith$default(desc, (CharSequence) labelName, false, 2, (Object) null);
                        charSequence = desc;
                        if (!zEndsWith$default) {
                            if (desc instanceof SpannableStringBuilder) {
                                spannableStringBuilder = (SpannableStringBuilder) desc;
                            } else {
                                spannableStringBuilder = new SpannableStringBuilder(desc);
                            }
                            spannableStringBuilder.append((CharSequence) " ");
                            spannableStringBuilder.append((CharSequence) labelName);
                            if (z) {
                                whiteBgColor = commentLinkLabel.getBgColor();
                                whiteTextColor = commentLinkLabel.getTextColor();
                            } else {
                                whiteBgColor = commentLinkLabel.getWhiteBgColor();
                                whiteTextColor = commentLinkLabel.getWhiteTextColor();
                            }
                            C04BV c04bv = new C04BV(context, whiteBgColor, labelName, whiteTextColor);
                            c04bv.l = commentLinkLabel.isAdHollowText();
                            spannableStringBuilder.setSpan(c04bv, spannableStringBuilder.length() - labelName.length(), spannableStringBuilder.length(), 17);
                            charSequence = spannableStringBuilder;
                        }
                    }
                }
            }
        }
        return charSequence;
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final void LJII(int i, long j, String enterFrom, String videoType, String groupId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        C03VX.LIZIZ(i, j, enterFrom, videoType, groupId);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(android.app.Activity r11, com.ss.android.ugc.aweme.kiwi.model.QModel r12, com.ss.android.ugc.aweme.feed.model.Aweme r13, java.lang.Object r14, java.lang.String r15, boolean r16) {
        /*
            r10 = this;
            r6 = r14
            com.ss.android.ugc.aweme.util.FeedCommentDialogParam r0 = com.ss.android.ugc.aweme.util.FeedCommentDialogParam.LIZ
            r0.getClass()
            boolean r2 = r6 instanceof com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam
            if (r2 != 0) goto L24
            boolean r0 = r6 instanceof X.C1072730due
            if (r0 != 0) goto L24
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "error videoCommentParam "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "buildBaseFeedParam"
            com.ss.android.agilelogger.ALog.e(r0, r1)
        L23:
            return
        L24:
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            r1 = 0
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r12 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r12
            if (r12 == 0) goto L48
            X.0tB6 r4 = r12.mFeedContext
            androidx.fragment.app.Fragment r3 = r12.fragment
        L31:
            r9 = r16
            r8 = r15
            r5 = r13
            if (r2 == 0) goto L4b
            if (r4 == 0) goto L65
            if (r3 == 0) goto L65
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r6 = (com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam) r6
            r0 = r3
            r1 = r4
            r2 = r5
            r3 = r6
            r4 = r8
            r5 = r9
            com.ss.android.ugc.aweme.util.FeedCommentDialogParam.LIZIZ(r0, r1, r2, r3, r4, r5)
            return
        L47:
            r12 = r1
        L48:
            r4 = r1
            r3 = r1
            goto L31
        L4b:
            boolean r0 = r6 instanceof X.C1072730due
            if (r0 == 0) goto L23
            if (r4 == 0) goto L6b
            if (r3 == 0) goto L6b
            X.0due r6 = (X.C1072730due) r6
            int r0 = r12.getPageType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r7 = com.im.infra.utils.NullableExtensionsKt.atLeastZeroInt(r0)
            com.ss.android.ugc.aweme.util.FeedCommentDialogParam.LIZJ(r3, r4, r5, r6, r7, r8, r9)
            return
        L65:
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r6 = (com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam) r6
            com.ss.android.ugc.aweme.util.FeedCommentDialogParam.LJI(r5, r6)
            return
        L6b:
            X.0due r6 = (X.C1072730due) r6
            if (r12 == 0) goto L77
            int r0 = r12.getPageType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L77:
            int r0 = com.im.infra.utils.NullableExtensionsKt.atLeastZeroInt(r1)
            com.ss.android.ugc.aweme.util.FeedCommentDialogParam.LJIIIZ(r6, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl.LJIJJLI(android.app.Activity, com.ss.android.ugc.aweme.kiwi.model.QModel, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object, java.lang.String, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.services.ICommonFeedService
    public final String LJJIIZI(String tag, String creativeId, String adId, String str, String enterMethod, List list) throws JSONException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        HardAdFeedbackMobHelper hardAdFeedbackMobHelper = HardAdFeedbackMobHelper.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tag", tag);
        HardAdFeedbackMobHelper.LIZ.getClass();
        jSONObject.put("enter_method", HardAdFeedbackMobHelper.LIZ(enterMethod));
        jSONObject.put("refer", HardAdFeedbackMobHelper.LIZ(enterMethod));
        jSONObject.put("ad_id", C0G0H.LIZIZ(adId));
        jSONObject.put("creative_id", C0G0H.LIZIZ(creativeId));
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdFeedbackTag adFeedbackTag = (AdFeedbackTag) it.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("dislike_id", adFeedbackTag.getId());
                jSONObject2.put("dislike_name", adFeedbackTag.getReportName());
                jSONArray.put(jSONObject2);
            }
        }
        jSONObject.put("dislike_list", jSONArray.toString());
        jSONObject.put("log_extra", str);
        jSONObject.put("dislike_ad_type", "aweme_webcast");
        jSONObject.put("is_positive", 0);
        try {
            C1561650qdE c1561650qdE = new C1561650qdE(HardAdFeedbackMobHelper.LIZIZ);
            c1561650qdE.LJFF = "application/json";
            c1561650qdE.LIZJ = true;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            c1561650qdE.LJ = bytes;
            AbstractC1518490pVc abstractC1518490pVcLIZIZ = c1561650qdE.LIZIZ();
            if (abstractC1518490pVcLIZIZ != null) {
                return abstractC1518490pVcLIZIZ.LJ();
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.mod1.bu.har3.fee2.rea24.har7", "relivadfee", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
