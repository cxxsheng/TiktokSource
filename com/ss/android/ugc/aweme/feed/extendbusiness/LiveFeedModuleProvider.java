package com.ss.android.ugc.aweme.feed.extendbusiness;

import X.C818150VwQ;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPhase;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPriority;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.live.liveat.LiveAtStatusObserver;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes12.dex */
public final class LiveFeedModuleProvider implements IExtendFeedRootUIModuleExtension {
    public static LiveFeedModuleProvider LIZJ() {
        return new LiveFeedModuleProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension
    public final List<QIPresenter> LIZ(FeedRootModuleConfig feedRootModuleConfig, VideoItemParams videoItemParams, View rootView, View quickRootView, IExtendFeedRootUIModuleExtension.FeedType type) {
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(quickRootView, "quickRootView");
        Intrinsics.checkNotNullParameter(type, "type");
        return CollectionsKt__CollectionsJVMKt.listOf(new C818150VwQ() { // from class: X.03XY
            public final C19S9 a = new InterfaceC21581719Rk() { // from class: X.19S9
                @Override // X.InterfaceC21581719Rk
                public C19SC provideCommonConfigInterceptor() {
                    return null;
                }

                @Override // X.InterfaceC21581719Rk
                public List<C19TB> provideObserver() {
                    return CollectionsKt__CollectionsJVMKt.listOf(LiveAtStatusObserver.LIZ);
                }

                @Override // X.InterfaceC21581719Rk, X.InterfaceC547400LSd
                public Map<String, Integer> providePriorityInfo() {
                    return new LinkedHashMap();
                }

                @Override // X.InterfaceC21581719Rk, X.InterfaceC547400LSd
                public Map<String, String> providePrioritySceneInfo() {
                    return new LinkedHashMap();
                }

                @Override // X.InterfaceC21581719Rk
                public List<C19S5> provideEventListener(MensaContext mensaContext) {
                    Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
                    return CollectionsKt__CollectionsKt.emptyList();
                }

                @Override // X.InterfaceC21581719Rk
                public List<MensaTransformParent> provideTransforms(MensaContext mensaContext) {
                    Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
                    return CollectionsKt__CollectionsJVMKt.listOf(new MensaTransformParent() { // from class: X.19SA
                        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
                        public final MensaTransformPhase LIZIZ() {
                            return MensaTransformPhase.BEFORE_LAYOUT;
                        }

                        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
                        public final MensaTransformPriority LIZJ() {
                            return MensaTransformPriority.LIVE_AT_STATUS;
                        }

                        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
                        public final boolean LJFF(MensaContext mContext, Aweme aweme) {
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                            Intrinsics.checkNotNullParameter(mContext, "mContext");
                            if (LJII(mContext, aweme) != 0) {
                                return true;
                            }
                            return false;
                        }

                        public static int LJII(MensaContext mensaContext2, Aweme aweme) {
                            List<TextExtraStruct> textExtra;
                            Object next;
                            String desc;
                            if (C3066010r.LIZ() == 1 && aweme != null && !aweme.isAd() && aweme.liveAtStatusStart != 0 && LJIIIIZZ(mensaContext2, aweme) != 0) {
                                return 1;
                            }
                            if (C3066010r.LIZ() == 2 && aweme.liveAtStatusStart != 0 && (textExtra = aweme.getTextExtra()) != null) {
                                Iterator<T> it = textExtra.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (((TextExtraStruct) next).getType() == 0) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                TextExtraStruct textExtraStruct = (TextExtraStruct) next;
                                if (textExtraStruct != null && textExtraStruct.getStart() == 0 && (desc = aweme.getDesc()) != null && desc.length() == textExtraStruct.getEnd()) {
                                    return 2;
                                }
                            }
                            return 0;
                        }

                        public static int LJIIIIZZ(MensaContext mensaContext2, Aweme aweme) {
                            Object next;
                            Aweme aweme2;
                            String desc;
                            Character orNull;
                            String desc2 = aweme.getDesc();
                            if (desc2 == null) {
                                return 0;
                            }
                            SpannableStringBuilder spannableStringBuilder = mensaContext2.getMParams().LJI;
                            List<TextExtraStruct> textExtra = aweme.getTextExtra();
                            if (textExtra != null) {
                                Iterator<T> it = textExtra.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        TextExtraStruct textExtraStruct = (TextExtraStruct) next;
                                        if (textExtraStruct.getType() == 0 && textExtraStruct.getEnd() == aweme.liveAtStatusStart) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                TextExtraStruct textExtraStruct2 = (TextExtraStruct) next;
                                if (textExtraStruct2 == null || (aweme2 = mensaContext2.getMParams().LIZ) == null || (desc = aweme2.getDesc()) == null || (orNull = StringsKt___StringsKt.getOrNull(desc, textExtraStruct2.getStart())) == null || orNull.charValue() != '@' || desc2.length() < textExtraStruct2.getEnd() || spannableStringBuilder.length() < textExtraStruct2.getEnd() || textExtraStruct2.getStart() >= textExtraStruct2.getEnd()) {
                                    return 0;
                                }
                                try {
                                    String strSubstring = desc2.substring(textExtraStruct2.getStart(), textExtraStruct2.getEnd());
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    if (!StringsKt__StringsKt.contains$default((CharSequence) spannableStringBuilder, (CharSequence) strSubstring, false, 2, (Object) null)) {
                                        return 0;
                                    }
                                    if (StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, strSubstring, 0, false, 2, (Object) null) != textExtraStruct2.getStart()) {
                                        return StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, strSubstring, 0, false, 2, (Object) null) + (textExtraStruct2.getEnd() - textExtraStruct2.getStart());
                                    }
                                    return textExtraStruct2.getEnd();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv125.liv313", "gind", "java/lang/Exception", ProfileManager.VERSION);
                                    return 0;
                                }
                            }
                            return 0;
                        }

                        @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
                        public final boolean LJI(MensaContext mContext, Aweme aweme) {
                            int iLJIIIIZZ;
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                            Intrinsics.checkNotNullParameter(mContext, "mContext");
                            int iLJII = LJII(mContext, aweme);
                            if (iLJII == 0) {
                                return false;
                            }
                            try {
                                if (iLJII != 1) {
                                    if (iLJII == 2) {
                                        CharSequence charSequenceInsert = mContext.getMParams().LJI.insert(aweme.liveAtStatusStart, (CharSequence) "\u200b");
                                        LiveAtStatusObserver.LIZ.getClass();
                                        LiveAtStatusObserver.LJIILLIIL("insert");
                                        mContext.setSpannedDesc(this, charSequenceInsert);
                                        return true;
                                    }
                                } else {
                                    MensaParams mParams = mContext.getMParams();
                                    ScrollMentionTextView scrollMentionTextView = mParams.LIZIZ.LIZ;
                                    if (scrollMentionTextView == null || (iLJIIIIZZ = LJIIIIZZ(mContext, aweme)) == 0) {
                                        return false;
                                    }
                                    SpannableStringBuilder spannableStringBuilder = mParams.LJI;
                                    if (spannableStringBuilder.length() < iLJIIIIZZ) {
                                        return false;
                                    }
                                    SpannableStringBuilder spannableStringBuilderInsert = spannableStringBuilder.insert(iLJIIIIZZ, (CharSequence) "\u200b");
                                    LiveAtStatusObserver.LIZ.getClass();
                                    LiveAtStatusObserver.LJIILLIIL("insert");
                                    C1CI9 c1ci9LIZ = C1CI9.LIZ(R.drawable.__res_0x7f0814dc, C19RT.LIZJ(mContext));
                                    if (c1ci9LIZ == null) {
                                        return false;
                                    }
                                    c1ci9LIZ.setBounds((int) UIUtils.dip2Px(C19RT.LIZJ(mContext), 2.0f), (int) UIUtils.dip2Px(C19RT.LIZJ(mContext), 0.0f), (int) UIUtils.dip2Px(C19RT.LIZJ(mContext), 17.0f), (int) UIUtils.dip2Px(C19RT.LIZJ(mContext), 15.0f));
                                    C19U7 c19u7 = new C19U7(scrollMentionTextView, c1ci9LIZ, C19RT.LIZJ(mContext), C19RT.LIZIZ(mContext), C19RT.LJ(mContext));
                                    mContext.getMParams().LJJIJIIJI = c19u7;
                                    spannableStringBuilderInsert.setSpan(c19u7, iLJIIIIZZ, iLJIIIIZZ + 1, 33);
                                    mContext.setSpannedDesc(this, spannableStringBuilderInsert);
                                    C1241470iIo.LIZIZ(mContext, "LiveAtTransfrom", false);
                                }
                                return true;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv125.liv313", "tra2", "java/lang/Exception", ProfileManager.VERSION);
                                return false;
                            }
                        }
                    });
                }
            };

            @Override // X.C818150VwQ
            public final void unBindSafe() {
                C1025120cfr c1025120cfr;
                super.unBindSafe();
                VideoItemParams videoItemParams2 = this.videoItemParams;
                if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null) {
                    InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr);
                    if (C3066010r.LIZ() == 1) {
                        interfaceC1669210tQiLIZ.LIZLLL(InterfaceC21581719Rk.class, this.a);
                    }
                }
            }

            @Override // X.C818150VwQ
            public final void onBindSafe(QModel qModel) {
                C1025120cfr c1025120cfr;
                super.onBindSafe(qModel);
                VideoItemParams videoItemParams2 = this.videoItemParams;
                if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null) {
                    InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr);
                    if (C3066010r.LIZ() == 1) {
                        interfaceC1669210tQiLIZ.LIZIZ(InterfaceC21581719Rk.class, this.a);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension
    public final List<QUIModule> LIZIZ(FeedRootModuleConfig feedRootModuleConfig, View rootView, View quickRootView, String eventType, IExtendFeedRootUIModuleExtension.FeedType type, int i, BaseFeedPageParams baseFeedPageParams) {
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(quickRootView, "quickRootView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
