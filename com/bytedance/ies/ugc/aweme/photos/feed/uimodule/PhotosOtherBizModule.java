package com.bytedance.ies.ugc.aweme.photos.feed.uimodule;

import O.O;
import X.C818380Vwn;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.feed.desc.VideoConvertPhotoObserver;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentAsNoteExperiment;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.experiment.FeedShortDescShowExpansionExperiment;
import com.ss.android.ugc.aweme.feed.mask.ab.MaskHiderExp;
import com.ss.android.ugc.aweme.feed.mensa.MensaEventFunction;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPhase;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPriority;
import com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class PhotosOtherBizModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhotosOtherBizModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public PhotosOtherBizModule() {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C818380Vwn() { // from class: X.0tJy

            /* renamed from: m, reason: collision with root package name */
            public final C1665020tJx f3599m = new InterfaceC1347720l4B() { // from class: X.0tJx
                @Override // X.InterfaceC1347720l4B
                public final boolean interceptClick(View view) {
                    return false;
                }

                @Override // X.InterfaceC1347720l4B
                public final boolean interceptLongClick(View view) {
                    return false;
                }

                @Override // X.InterfaceC1347720l4B
                public final boolean LJIIZILJ(Aweme aweme) {
                    return C1664970tJs.LIZ(aweme);
                }

                @Override // X.InterfaceC1347720l4B
                public final Integer LJJIJL(Aweme aweme) {
                    if (C1664970tJs.LIZ(aweme)) {
                        return Integer.valueOf(R.string.__res_0x7f111b27);
                    }
                    return null;
                }
            };
            public final C1665050tK0 n = new InterfaceC965980b8T() { // from class: X.0tK0
                @Override // X.InterfaceC965980b8T
                public final void LIZ() {
                }

                @Override // X.InterfaceC965980b8T
                public final boolean LJJIFFI(Aweme aweme) {
                    if (!C21629519e6.LJJJIL(aweme) && ((Boolean) MaskHiderExp.LIZ.getValue()).booleanValue()) {
                        return false;
                    }
                    return true;
                }
            };
            public final C21581519Ri o = new InterfaceC21581719Rk() { // from class: X.19Ri
                public static final Map LIZ = new HashMap();
                public static final Map LIZIZ;

                static {
                    HashMap map = new HashMap();
                    LIZIZ = map;
                    map.put("provideTransforms", "mensa_priority_scene_photos");
                    map.put("provideEventListener", "mensa_priority_scene_photos");
                }

                @Override // X.InterfaceC21581719Rk, X.InterfaceC547400LSd
                public Map<String, Integer> providePriorityInfo() {
                    return LIZ;
                }

                @Override // X.InterfaceC21581719Rk, X.InterfaceC547400LSd
                public Map<String, String> providePrioritySceneInfo() {
                    return LIZIZ;
                }

                @Override // X.InterfaceC21581719Rk
                public C19SC provideCommonConfigInterceptor() {
                    return new C19SC() { // from class: X.19SB
                        public static final Map LIZ = new HashMap();
                        public static final Map LIZIZ;

                        static {
                            HashMap map = new HashMap();
                            LIZIZ = map;
                            map.put("provideEndOmitText", "mensa_priority_scene_photos");
                            map.put("provideToggleText", "mensa_priority_scene_photos");
                            map.put("avoidEnterMaskLayerByClickSpan", "mensa_priority_scene_photos");
                            map.put("forceShowExpand", "mensa_priority_scene_photos");
                        }

                        @Override // X.C19SC, X.InterfaceC547400LSd
                        public Map<String, Integer> providePriorityInfo() {
                            return LIZ;
                        }

                        @Override // X.C19SC, X.InterfaceC547400LSd
                        public Map<String, String> providePrioritySceneInfo() {
                            return LIZIZ;
                        }

                        public static boolean LIZ(Aweme aweme) {
                            if (AwemeRawAdExtensions.LJIIJ(aweme) || C21629519e6.LJJJZ(aweme) || !C1664950tJq.LJII(aweme) || !((Boolean) FeedShortDescShowExpansionExperiment.LIZ.getValue()).booleanValue()) {
                                return false;
                            }
                            return PhotosService.LIZIZ.LJJJ().isSlidesEnableDetail(aweme);
                        }

                        @Override // X.C19SC
                        public boolean avoidEnterMaskLayerByClickSpan(MensaContext mensaContext, Aweme aweme) {
                            Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
                            return C1664950tJq.LJII(C19RT.LIZIZ(mensaContext));
                        }

                        @Override // X.C19SC
                        public boolean forceShowExpand(MensaParams mensaParams, Aweme aweme) {
                            Intrinsics.checkNotNullParameter(mensaParams, "mensaParams");
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                            return LIZ(aweme);
                        }

                        @Override // X.C19SC
                        public String provideToggleText(MensaContext mensaContext, Aweme aweme) {
                            Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                            if (C21629519e6.LJJIIZ(aweme)) {
                                if (PoiCommentAsNoteExperiment.ClickType.LIZ()) {
                                    return "展开";
                                }
                                return C19RT.LIZJ(mensaContext).getString(R.string.__res_0x7f11844d);
                            }
                            if (C1664950tJq.LJII(aweme) && ((Boolean) FeedShortDescShowExpansionExperiment.LIZ.getValue()).booleanValue()) {
                                return "展开";
                            }
                            return null;
                        }

                        @Override // X.C19SC
                        public String provideEndOmitText(MensaContext mensaContext, Aweme aweme, boolean z, float f, int i) {
                            Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                            MensaParams mParams = mensaContext.getMParams();
                            if (!LIZ(aweme) || mParams.LJIJ > mParams.LIZJ() || z) {
                                return null;
                            }
                            if (f < i) {
                                return "...";
                            }
                            return "";
                        }
                    };
                }

                @Override // X.InterfaceC21581719Rk
                public List<C19TB> provideObserver() {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new C19TB[]{new C19TB() { // from class: X.19T7
                        @Override // X.C19TB
                        public final void LJIIJ(MensaContext mContext) {
                            Intrinsics.checkNotNullParameter(mContext, "mContext");
                            Fragment feedItemFragment = mContext.getFeedItemFragment();
                            if (feedItemFragment == null) {
                                return;
                            }
                            LJIILJJIL(mContext, (FeedItemFragmentVM) mContext.getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment));
                        }

                        @Override // X.C19TB
                        public final void LJIIJJI(final MensaContext mContext) {
                            QLiveData<Integer> qLiveData;
                            Intrinsics.checkNotNullParameter(mContext, "mContext");
                            Fragment feedItemFragment = mContext.getFeedItemFragment();
                            if (feedItemFragment == null) {
                                return;
                            }
                            C1655810t56 c1655810t56 = (C1655810t56) mContext.getQContext().asyncVmOfFragment(C1655810t56.class, feedItemFragment);
                            if (c1655810t56 != null && (qLiveData = c1655810t56.z) != null) {
                                qLiveData.observe(feedItemFragment, new AbstractC1321470kNq<Integer>() { // from class: X.19TH
                                    @Override // X.AbstractC1321470kNq
                                    public final void LIZ(Integer num) {
                                        mContext.getMParams().LJJIIZI = num.intValue();
                                    }
                                });
                            }
                            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) mContext.getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
                            LJIILJJIL(mContext, feedItemFragmentVM);
                            if (feedItemFragmentVM != null) {
                                mContext.getMParams();
                            }
                        }

                        public static void LJIILJJIL(final MensaContext mensaContext, final FeedItemFragmentVM feedItemFragmentVM) {
                            final String aid;
                            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mensaContext.getQContext().getUiManager().rootView(), R.id.ig__res_0x7f0a3aac);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                                return;
                            }
                            Aweme aweme = mensaContext.getMParams().LIZ;
                            if (aweme != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0i1k
                                @Override // android.view.View.OnLayoutChangeListener
                                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                    MutableLiveData<Integer> mutableLiveData;
                                    Integer numValueOf;
                                    MutableLiveData<Pair<String, Integer>> mutableLiveData2;
                                    view.removeOnLayoutChangeListener(this);
                                    int top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTop();
                                    FeedItemFragmentVM feedItemFragmentVM2 = feedItemFragmentVM;
                                    if (feedItemFragmentVM2 != null && (mutableLiveData2 = feedItemFragmentVM2.J6) != null) {
                                        mutableLiveData2.setValue(TuplesKt.to(aid, Integer.valueOf(top)));
                                    }
                                    FeedItemFragmentVM feedItemFragmentVM3 = feedItemFragmentVM;
                                    if (feedItemFragmentVM3 != null && (mutableLiveData = feedItemFragmentVM3.K6) != null) {
                                        ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mensaContext);
                                        if (scrollMentionTextViewLIZLLL != null) {
                                            numValueOf = Integer.valueOf(scrollMentionTextViewLIZLLL.getLineCount());
                                        } else {
                                            numValueOf = null;
                                        }
                                        mutableLiveData.setValue(numValueOf);
                                    }
                                }
                            });
                        }
                    }, VideoConvertPhotoObserver.LIZ});
                }

                @Override // X.InterfaceC21581719Rk
                public List<C19S5> provideEventListener(MensaContext mensaContext) {
                    Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
                    return CollectionsKt__CollectionsJVMKt.listOf(C19PX.LIZ);
                }

                @Override // X.InterfaceC21581719Rk
                public List<MensaTransformParent> provideTransforms(MensaContext mensaContext) {
                    Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
                    return CollectionsKt__CollectionsKt.mutableListOf(new MensaTransformParent() { // from class: X.19RP
                        public static final MensaTransformPriority c = MensaTransformPriority.SLIDES_PHOTOS_DESC;
                        public static final MensaTransformPhase d = MensaTransformPhase.BEFORE_LAYOUT;

                        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
                        public final MensaTransformPhase LIZIZ() {
                            return d;
                        }

                        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
                        public final MensaTransformPriority LIZJ() {
                            return c;
                        }

                        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
                        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                            Intrinsics.checkNotNullParameter(mContext, "mContext");
                            MensaCommonHelper.LIZ.getClass();
                            PhotosService photosService = PhotosService.LIZIZ;
                            if (!photosService.LJIIL(aweme)) {
                                if (C21629519e6.LJJJZ(aweme) && photosService.LJIIL(aweme)) {
                                    return true;
                                }
                                return false;
                            }
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
                        public final boolean LJI(MensaContext mContext, Aweme aweme) {
                            boolean z;
                            int length;
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                            Intrinsics.checkNotNullParameter(mContext, "mContext");
                            SpannableStringBuilder spannedDesc = mContext.getMParams().LJI;
                            Intrinsics.checkNotNullParameter(spannedDesc, "spannedDesc");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            String strLJ = C811920VmN.LJ(aweme);
                            if (!C21629519e6.LJJJIL(aweme) || (!CommonAdDataBaseUtils.LJL(aweme) && (aweme.isAd() || aweme.isStory()))) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (strLJ != null && !StringsKt__StringsKt.isBlank(strLJ)) {
                                if (C811920VmN.LJ(aweme).length() > 0 && C811920VmN.LIZ(aweme).length() > 0) {
                                    Appendable appendableAppend = spannableStringBuilder.append((CharSequence) strLJ);
                                    Intrinsics.checkNotNullExpressionValue(appendableAppend, "append(...)");
                                    Intrinsics.checkNotNullExpressionValue(appendableAppend.append('\n'), "append(...)");
                                } else {
                                    spannableStringBuilder.append((CharSequence) strLJ);
                                }
                                length = spannableStringBuilder.length();
                            } else {
                                length = 1;
                            }
                            if (spannableStringBuilder.length() >= spannedDesc.length()) {
                                spannedDesc = spannableStringBuilder;
                            } else {
                                try {
                                    CharSequence charSequenceSubSequence = spannedDesc.subSequence(length - 1, spannedDesc.length());
                                    if (!C21629519e6.LJJJZ(aweme)) {
                                        if (!z) {
                                            DescCommonHelper descCommonHelper = DescCommonHelper.LIZ;
                                            charSequenceSubSequence = DescCommonHelper.LJIIIIZZ(charSequenceSubSequence);
                                        } else {
                                            DescCommonHelper descCommonHelper2 = DescCommonHelper.LIZ;
                                            charSequenceSubSequence = DescCommonHelper.LJI(charSequenceSubSequence);
                                        }
                                    }
                                    SpannableStringBuilder spannableStringBuilderInsert = FeedDescExternalKt.LJII(charSequenceSubSequence, true).insert(0, (CharSequence) spannableStringBuilder);
                                    Intrinsics.checkNotNullExpressionValue(spannableStringBuilderInsert, "insert(...)");
                                    spannedDesc = spannableStringBuilderInsert;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.sli.ut.sli34", "gsli1londes1", "java/lang/Throwable", ProfileManager.VERSION);
                                    Object objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                                        CrashlyticsWrapper.log("getSlidesLongDesc", O.C("aid ", aweme.getAid()));
                                    }
                                }
                            }
                            mContext.setSpannedDesc(this, spannedDesc);
                            return true;
                        }
                    });
                }
            };
            public final C1665040tJz p = new InterfaceC1031800cqd() { // from class: X.0tJz
                @Override // X.InterfaceC1031800cqd
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.InterfaceC1031800cqd
                public final boolean LJJIJLIJ(Aweme aweme) {
                    return true;
                }

                @Override // X.InterfaceC1031800cqd
                public final MensaEventFunction getFunction() {
                    return MensaEventFunction.PIC_MORE;
                }

                @Override // X.InterfaceC1031800cqd
                public final void LJIILLIIL(Aweme aweme) {
                    LJJJJL(aweme, "photo_label_blank");
                }

                @Override // X.InterfaceC1031800cqd
                public final boolean LJJI(Aweme aweme) {
                    return PhotosService.LIZIZ.LJIIL(aweme);
                }

                @Override // X.InterfaceC1031800cqd
                public final void LJJIIJZLJL(Aweme aweme) {
                    LJJJJL(aweme, "time_label");
                }

                @Override // X.InterfaceC1031800cqd
                public final boolean LJFF(Aweme aweme) {
                    boolean z = false;
                    if (aweme != null && aweme.isStory()) {
                        z = true;
                    }
                    return !z;
                }

                @Override // X.InterfaceC1031800cqd
                public final void LJJJI(Aweme aweme, String processId) {
                    Intrinsics.checkNotNullParameter(processId, "processId");
                    LJJJJL(aweme, "caption_blank");
                }

                public final void LJJJJL(Aweme aweme, String str) {
                    C21629419e5 c21629419e5;
                    InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.LIZ.videoItemParams.mOnInternalEventListener;
                    if (aweme != null) {
                        c21629419e5 = new C21629419e5(70, aweme);
                        c21629419e5.LJIIL = str;
                    } else {
                        c21629419e5 = null;
                    }
                    interfaceC2238708j8.onInternalEvent(c21629419e5);
                }
            };

            @Override // X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
            public final void mustUnbind() {
                C1025120cfr c1025120cfr;
                super.mustUnbind();
                VideoItemParams videoItemParams = this.videoItemParams;
                if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
                    InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr);
                    interfaceC1669210tQiLIZ.LIZLLL(InterfaceC21581719Rk.class, this.o);
                    interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1347720l4B.class, this.f3599m);
                    interfaceC1669210tQiLIZ.LIZLLL(InterfaceC965980b8T.class, this.n);
                    interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1031800cqd.class, this.p);
                }
            }

            @Override // X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
            public final void mustBind(QModel qModel, QUIManager qUIManager) {
                C1025120cfr c1025120cfr;
                super.mustBind(qModel, qUIManager);
                VideoItemParams videoItemParams = this.videoItemParams;
                if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
                    this.e = (FeedItemFragmentVM) CommonUtilsKt.LJJIJIIJI(FeedItemFragmentVM.class, c1025120cfr);
                    InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr);
                    interfaceC1669210tQiLIZ.LIZIZ(InterfaceC21581719Rk.class, this.o);
                    interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1347720l4B.class, this.f3599m);
                    interfaceC1669210tQiLIZ.LIZIZ(InterfaceC965980b8T.class, this.n);
                    interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1031800cqd.class, this.p);
                }
            }
        });
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new View(context);
    }
}
