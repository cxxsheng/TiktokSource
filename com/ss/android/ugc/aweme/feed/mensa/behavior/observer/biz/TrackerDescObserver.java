package com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz;

import X.C1220550hl4;
import X.C1229410hzM;
import X.C1671410tUG;
import X.C19RT;
import X.C19S2;
import X.C19S4;
import X.C19S8;
import X.C19SF;
import X.C19SN;
import X.C19TB;
import X.C21583619Sd;
import X.C554160Lhb;
import Y.ACallableS431S0100000_44;
import Y.AObserverS272S0100000_44;
import android.text.SpannableStringBuilder;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mensa.MensaEventFunction;
import com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TrackerDescObserver;
import com.ss.android.ugc.aweme.feed.mensa.config.FeedVideoTitleEventExp;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaFunctionType;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaViewProperty;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.SearchBadgeReplaceSpan;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS162S0400000_44;
import kotlin.jvm.internal.ALambdaS66S0500000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class TrackerDescObserver extends C19TB {
    public WeakReference<MensaContext> LIZ = new WeakReference<>(null);
    public final AObserverS272S0100000_44 LIZIZ = new AObserverS272S0100000_44(this, 14);

    @Override // X.C19TB
    public final void LJ(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        mContext.getMParams().LJJJIL.clear();
    }

    @Override // X.C19TB
    public final void LJII(final MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        mContext.runOnWork(new Runnable() { // from class: X.19PY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<TextExtraStruct> textExtra;
                TrackerDescObserver trackerDescObserver = this.a;
                MensaContext mensaContext = mContext;
                trackerDescObserver.getClass();
                Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
                if (awemeLIZIZ != null && (textExtra = awemeLIZIZ.getTextExtra()) != null && !textExtra.isEmpty()) {
                    MensaParams mParams = mensaContext.getMParams();
                    if (mParams.LJIILLIIL <= 1) {
                        Task.call(new ACallableS431S0100000_44((Function0) new ALambdaS162S0400000_44((List) textExtra, (List<TextExtraStruct>) mParams, (MensaParams) mensaContext, (MensaContext) trackerDescObserver, (TrackerDescObserver) 5), 4), MobClickHelper.getExecutorService());
                    }
                }
                this.a.getClass();
            }
        });
    }

    @Override // X.C19TB
    public final void LJIIIZ(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        LJIILJJIL(mContext);
    }

    @Override // X.C19TB
    public final void LJIIJ(final MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        mContext.runOnWork(new Runnable() { // from class: X.19Sj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIZILJ(mContext);
                TrackerDescObserver trackerDescObserver = this.a;
                MensaContext mensaContext = mContext;
                trackerDescObserver.getClass();
                TrackerDescObserver.LJIJ(mensaContext);
                TrackerDescObserver trackerDescObserver2 = this.a;
                MensaContext mensaContext2 = mContext;
                trackerDescObserver2.getClass();
                TrackerDescObserver.LJIILLIIL(mensaContext2);
                TrackerDescObserver trackerDescObserver3 = this.a;
                MensaContext mensaContext3 = mContext;
                trackerDescObserver3.getClass();
                TrackerDescObserver.LJIJI(mensaContext3);
            }
        });
    }

    @Override // X.C19TB
    public final void LJIIJJI(final MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        mContext.runOnWork(new Runnable() { // from class: X.19Sk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIZILJ(mContext);
                TrackerDescObserver trackerDescObserver = this.a;
                MensaContext mensaContext = mContext;
                trackerDescObserver.getClass();
                TrackerDescObserver.LJIJ(mensaContext);
                TrackerDescObserver trackerDescObserver2 = this.a;
                MensaContext mensaContext2 = mContext;
                trackerDescObserver2.getClass();
                TrackerDescObserver.LJIILLIIL(mensaContext2);
                TrackerDescObserver trackerDescObserver3 = this.a;
                MensaContext mensaContext3 = mContext;
                trackerDescObserver3.getClass();
                TrackerDescObserver.LJIJI(mensaContext3);
            }
        });
    }

    @Override // X.C19TB
    public final void LIZJ(final MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        mContext.getMParams().LJJIL = true;
        mContext.runOnWork(new Runnable() { // from class: X.19Si
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIZILJ(mContext);
                TrackerDescObserver trackerDescObserver = this.a;
                MensaContext mensaContext = mContext;
                trackerDescObserver.getClass();
                TrackerDescObserver.LJIJ(mensaContext);
                TrackerDescObserver trackerDescObserver2 = this.a;
                MensaContext mensaContext2 = mContext;
                trackerDescObserver2.getClass();
                TrackerDescObserver.LJIILLIIL(mensaContext2);
                TrackerDescObserver trackerDescObserver3 = this.a;
                MensaContext mensaContext3 = mContext;
                trackerDescObserver3.getClass();
                TrackerDescObserver.LJIJI(mensaContext3);
            }
        });
    }

    @Override // X.C19TB
    public final void LIZLLL(final MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        mContext.getMParams().LJJIL = false;
        mContext.getMParams().LJJIFFI = false;
        mContext.getMParams().LJJII = false;
        mContext.getMParams().LJJJJ = null;
        mContext.getMParams().LJJJJI = false;
        mContext.runOnWork(new Runnable(this) { // from class: X.19PU
            public CallbackRunnable _d_p;
            public final /* synthetic */ TrackerDescObserver b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                CharSequence charSequence;
                String str2;
                if (!mContext.getMParams().LIZLLL().isEmpty()) {
                    TrackerDescObserver trackerDescObserver = this.b;
                    MensaContext mensaContext = mContext;
                    trackerDescObserver.getClass();
                    Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
                    if (awemeLIZIZ != null) {
                        String strLJ = C19RT.LJ(mensaContext);
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        if (C21629519e6.LJJJIL(awemeLIZIZ)) {
                            str2 = "aweme_image";
                        } else {
                            str2 = "aweme_video";
                        }
                        eventMapBuilder.appendParam("enter_group_type", str2);
                        eventMapBuilder.appendParam("words_source", "title_named_entity");
                        eventMapBuilder.appendParam("search_position", strLJ);
                        String aid = awemeLIZIZ.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        eventMapBuilder.appendParam("enter_group_id", aid);
                        eventMapBuilder.appendParam("words_num", mensaContext.getMParams().LIZLLL().size());
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TrackerDescObserver", "com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TrackerDescObserver", "trackSearchEntityWordsShowIfNeeded", "(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;)V", "0");
                    }
                    TrackerDescObserver trackerDescObserver2 = this.b;
                    MensaContext mensaContext2 = mContext;
                    trackerDescObserver2.getClass();
                    MensaParams mParams = mensaContext2.getMParams();
                    Aweme aweme = mParams.LIZ;
                    if (aweme != null) {
                        LinkedHashMap<TextExtraStruct, Boolean> linkedHashMapLIZLLL = mParams.LIZLLL();
                        if (!linkedHashMapLIZLLL.isEmpty()) {
                            CharSequence charSequence2 = mParams.LJII;
                            int i = 0;
                            if (!mParams.LJIILL && (charSequence = mParams.LJIIIZ) != null && charSequence.length() != 0) {
                                charSequence2 = mParams.LJIIIZ;
                            }
                            if (charSequence2 != null && charSequence2.length() != 0) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (Map.Entry<TextExtraStruct, Boolean> entry : linkedHashMapLIZLLL.entrySet()) {
                                    if (!entry.getValue().booleanValue()) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                int i2 = 0;
                                for (Object obj : linkedHashMap.keySet()) {
                                    i++;
                                    if (i2 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
                                    linkedHashMapLIZLLL.put(textExtraStruct, Boolean.TRUE);
                                    if (charSequence2.length() > textExtraStruct.getStart()) {
                                        EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                                        if (C21629519e6.LJJJIL(aweme)) {
                                            str = "aweme_image";
                                        } else {
                                            str = "aweme_video";
                                        }
                                        eventMapBuilder2.appendParam("enter_group_type", str);
                                        eventMapBuilder2.appendParam("words_source", "title_named_entity");
                                        eventMapBuilder2.appendParam("search_position", C19RT.LJ(mensaContext2));
                                        String aid2 = aweme.getAid();
                                        if (aid2 == null) {
                                            aid2 = "";
                                        }
                                        eventMapBuilder2.appendParam("enter_group_id", aid2);
                                        String searchQueryId = textExtraStruct.getSearchQueryId();
                                        if (searchQueryId == null) {
                                            searchQueryId = "";
                                        }
                                        eventMapBuilder2.appendParam("group_id", searchQueryId);
                                        String searchText = textExtraStruct.getSearchText();
                                        if (searchText == null) {
                                            searchText = "";
                                        }
                                        eventMapBuilder2.appendParam("words_content", searchText);
                                        eventMapBuilder2.appendParam("words_position", "" + i2);
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TrackerDescObserver", "com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TrackerDescObserver", "trackSearchEntityWordShowIfNeeded", "(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;)V", "0");
                                    }
                                    i2 = i;
                                }
                            }
                        }
                    }
                    mContext.getMParams().LIZLLL().clear();
                }
            }
        });
    }

    public static void LJIILLIIL(MensaContext mensaContext) {
        String desc;
        String str;
        Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ != null && (desc = awemeLIZIZ.getDesc()) != null && desc.length() != 0 && !mensaContext.getMParams().LJJII && mensaContext.getMParams().LJJIL && mensaContext.getRenderCounter() == 1) {
            mensaContext.getMParams().LJJII = true;
            Aweme awemeLIZIZ2 = C19RT.LIZIZ(mensaContext);
            if (awemeLIZIZ2 != null && C1671410tUG.LIZLLL(awemeLIZIZ2)) {
                str = "pic_more";
            } else {
                str = "video_more";
            }
            LJIILL(mensaContext, "caption", str);
        }
    }

    public final void LJIIZILJ(MensaContext mensaContext) {
        List<TextExtraStruct> textExtra;
        Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ != null && (textExtra = awemeLIZIZ.getTextExtra()) != null && !textExtra.isEmpty()) {
            MensaParams mParams = mensaContext.getMParams();
            if (!mParams.LJJIL || mParams.LJJIJLIJ) {
                return;
            }
            CharSequence charSequence = mParams.LJIIIZ;
            if ((charSequence != null || (charSequence = mParams.LJII) != null) && charSequence.length() != 0) {
                mParams.LJJIJLIJ = true;
                Task.call(new ACallableS431S0100000_44((Function0) new ALambdaS66S0500000_44((List) textExtra, (List<TextExtraStruct>) mParams, (MensaParams) charSequence, (CharSequence) mensaContext, (MensaContext) this, (TrackerDescObserver) 1), 4), MobClickHelper.getExecutorService());
            }
        }
    }

    public static void LJIILJJIL(MensaContext mensaContext) {
        String str;
        String[] strArr = FeedVideoTitleEventExp.LIZ;
        if (!FeedVideoTitleEventExp.LIZ(C19RT.LJ(mensaContext))) {
            return;
        }
        VideoItemParams videoItemParams = mensaContext.getMParams().LIZJ;
        if (videoItemParams != null && videoItemParams.isDetailPagePanelShow) {
            return;
        }
        C21583619Sd c21583619Sd = mensaContext.getMParams().LJJJJ;
        if (c21583619Sd != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - c21583619Sd.LIZIZ;
            MensaFunctionType functionType = c21583619Sd.LIZ;
            Intrinsics.checkNotNullParameter(functionType, "functionType");
            MensaParams mParams = mensaContext.getMParams();
            Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
            if (awemeLIZIZ != null) {
                boolean z = mParams.LJJIII;
                String strLIZIZ = C19SF.LIZIZ(awemeLIZIZ, z);
                MensaViewProperty mensaViewPropertyLJII = mParams.LJII();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", C19RT.LJ(mensaContext));
                eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZIZ.getAid());
                eventMapBuilderNewBuilder.appendParam("author_id", awemeLIZIZ.getAuthorUid());
                String str2 = ProfileManager.VERSION;
                if (!z) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("is_fold", str);
                eventMapBuilderNewBuilder.appendParam("title_status", strLIZIZ);
                if (!awemeLIZIZ.isAd()) {
                    str2 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("if_ad", str2);
                eventMapBuilderNewBuilder.appendParam("fold_height", C19SF.LJI(mensaViewPropertyLJII.LJIIJ));
                eventMapBuilderNewBuilder.appendParam("expand_height", C19SF.LJI(mensaViewPropertyLJII.LJIIJJI));
                eventMapBuilderNewBuilder.appendParam("width", C19SF.LJI(mensaViewPropertyLJII.LJIIL));
                eventMapBuilderNewBuilder.appendParam("fold_area", C19SF.LJI(mensaViewPropertyLJII.LJIILIIL));
                eventMapBuilderNewBuilder.appendParam("expand_area", C19SF.LJI(mensaViewPropertyLJII.LJIILJJIL));
                eventMapBuilderNewBuilder.appendParam("function_type", functionType.getValue());
                eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                eventMapBuilderNewBuilder.appendParam("aweme_type", awemeLIZIZ.getAwemeType());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_video_title_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.mensa.external.MensaEventTracker", "com.ss.android.ugc.aweme.feed.mensa.external.MensaEventTracker", "reportFeedVideoTitleDuration", "(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaFunctionType;J)V", "0");
            }
        }
        mensaContext.getMParams().LJJJJ = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJ(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r4) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiment.FeedEnterDetailPageCoverAllExperiment.LIZ
            java.lang.String r1 = X.C19RT.LJ(r4)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r4)
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.FeedEnterDetailPageCoverAllExperiment.LIZJ(r0, r1)
            r3 = 1
            if (r0 != 0) goto L80
            boolean r0 = X.C19SK.LIZ
            java.lang.String r1 = X.C19RT.LJ(r4)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r4)
            boolean r0 = X.C19SK.LIZ(r0, r1)
            if (r0 != 0) goto L80
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp$Config r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LIZ
            java.lang.String r1 = X.C19RT.LJ(r4)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r4)
            boolean r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LIZ(r0, r1)
            if (r0 != 0) goto L80
            r1 = 0
        L32:
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r0 = r4.getMParams()
            boolean r0 = r0.LJIJJLI
            if (r0 != 0) goto L3c
            if (r1 == 0) goto L7d
        L3c:
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r0 = r4.getMParams()
            boolean r0 = r0.LJJIFFI
            if (r0 != 0) goto L7d
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r0 = r4.getMParams()
            boolean r0 = r0.LJJIL
            if (r0 == 0) goto L7d
            int r0 = r4.getRenderCounter()
            if (r0 != r3) goto L7d
            com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r0 = r4.getMParams()
            r0.LJJIFFI = r3
            com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp$Config r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LIZ
            java.lang.String r1 = X.C19RT.LJ(r4)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r4)
            boolean r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp.LIZ(r0, r1)
            java.lang.String r2 = "pic_more"
            java.lang.String r1 = "video_more"
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r4)
            if (r0 == 0) goto L7e
            boolean r0 = X.C1671410tUG.LIZLLL(r0)
            if (r0 != r3) goto L7e
        L78:
            java.lang.String r0 = "ai_parse"
            LJIILL(r4, r0, r2)
        L7d:
            return
        L7e:
            r2 = r1
            goto L78
        L80:
            r1 = 1
            goto L32
        L82:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r4)
            if (r0 == 0) goto L94
            boolean r0 = X.C1671410tUG.LIZLLL(r0)
            if (r0 != r3) goto L94
        L8e:
            java.lang.String r0 = "btn"
            LJIILL(r4, r0, r2)
            return
        L94:
            r2 = r1
            goto L8e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TrackerDescObserver.LJIJ(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext):void");
    }

    public static void LJIJI(MensaContext mensaContext) {
        List list;
        String[] strArr = FeedVideoTitleEventExp.LIZ;
        if (!FeedVideoTitleEventExp.LIZ(C19RT.LJ(mensaContext))) {
            return;
        }
        MensaParams mParams = mensaContext.getMParams();
        if (!mParams.LJJIL || mensaContext.isRendering() || mParams.LJJJJI) {
            return;
        }
        mParams.LJJJJI = true;
        SpannableStringBuilder spannableStringBuilder = mParams.LJI;
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        List<MensaFunctionType> list2 = mensaContext.getMParams().LJJJIL;
        MensaFunctionType mensaFunctionType = MensaFunctionType.CAPTION;
        if (list2.contains(mensaFunctionType)) {
            C19SF.LJFF(mensaContext, CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS403S0000000_44.get$arr$(140), 30, null));
            return;
        }
        list2.add(mensaFunctionType);
        Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length() - 1, Object.class);
        Intrinsics.checkNotNull(spans);
        for (Object obj : spans) {
            if (obj instanceof C1220550hl4) {
                C19S4 c19s4 = C19S4.LIZ;
                TextExtraStruct textExtraStruct = ((C1220550hl4) obj).c;
                c19s4.getClass();
                int i = C19S8.LIZ[C19S4.LJ(mensaContext, textExtraStruct).ordinal()];
                if (i != 2 && i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i == 6) {
                                list2.add(MensaFunctionType.CO_SHOOT);
                            }
                        } else {
                            list2.add(MensaFunctionType.AT);
                        }
                    } else {
                        list2.add(MensaFunctionType.COMMENT);
                    }
                } else {
                    list2.add(MensaFunctionType.HASHTAG);
                }
            } else if (obj instanceof SearchBadgeReplaceSpan) {
                list2.add(MensaFunctionType.SEARCH_WORDS);
            }
        }
        synchronized (list2) {
            list = CollectionsKt___CollectionsKt.toList(list2);
        }
        C19SF.LJFF(mensaContext, CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.filterNotNull(list), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS403S0000000_44.get$arr$(141), 30, null));
    }

    @Override // X.C19TB
    public final void LJIILIIL(MensaContext mContext, C19SN scope, MensaEventFunction function) {
        MensaFunctionType mensaFunctionType;
        C554160Lhb c554160LhbLIZJ;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(function, "function");
        super.LJIILIIL(mContext, scope, function);
        String[] strArr = FeedVideoTitleEventExp.LIZ;
        if (FeedVideoTitleEventExp.LIZ(C19RT.LJ(mContext)) && C19S8.LIZ[function.ordinal()] == 1) {
            if (Intrinsics.areEqual(scope, C19S2.LIZIZ)) {
                mensaFunctionType = MensaFunctionType.MORE;
            } else {
                mensaFunctionType = MensaFunctionType.CAPTION;
            }
            mContext.getMParams().LJJJJ = new C21583619Sd(mensaFunctionType, System.currentTimeMillis());
            this.LIZ = new WeakReference<>(mContext);
            Fragment feedItemFragment = mContext.getFeedItemFragment();
            if (feedItemFragment != null && (c554160LhbLIZJ = C1229410hzM.LIZJ(mContext.getQContext().context())) != null && (qLiveData = c554160LhbLIZJ.a) != null) {
                qLiveData.observe(feedItemFragment, this.LIZIZ);
            }
        }
    }

    public static void LJIILL(MensaContext mensaContext, String str, String str2) {
        boolean z;
        String str3;
        String str4;
        MensaParams mParams = mensaContext.getMParams();
        Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ == null) {
            return;
        }
        boolean z2 = mParams.LJJIII;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String desc = awemeLIZIZ.getDesc();
        if (desc != null && desc.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str5 = ProfileManager.VERSION;
        if (z) {
            str3 = "0";
        } else if (z2) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "2";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", C19RT.LJ(mensaContext));
        eventMapBuilder.appendParam("process_id", string);
        eventMapBuilder.appendParam("group_id", awemeLIZIZ.getAid());
        eventMapBuilder.appendParam("author_id", awemeLIZIZ.getAuthorUid());
        if (!z2) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("is_fold", str4);
        eventMapBuilder.appendParam("title_status", str3);
        if (!awemeLIZIZ.isAd()) {
            str5 = "0";
        }
        eventMapBuilder.appendParam("if_ad", str5);
        eventMapBuilder.appendParam("show_method", str);
        eventMapBuilder.appendParam("function_name", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title_function_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TrackerDescObserver", "com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TrackerDescObserver", "mobFunctionShow", "(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
