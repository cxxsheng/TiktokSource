package kotlin.jvm.internal;

import X.C1857120yJn;
import X.C19460310y6;
import X.C1D5L;
import X.C1D5M;
import X.C1D5N;
import X.C1D5P;
import X.C1D5Q;
import X.C1D5R;
import X.C1D5S;
import X.C1D6J;
import X.C1D6M;
import X.C1DN9;
import X.C1DSB;
import X.C1DTM;
import X.C2241731Chs;
import X.C2242211Cie;
import X.C2254461D5t;
import X.C2254471D5u;
import X.C2254481D5v;
import X.C2254501D5x;
import X.C2259911DQs;
import X.InterfaceC2254491D5w;
import X.ViewOnClickListenerC2242151CiY;
import android.content.Context;
import android.text.format.DateUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.beat.api.BeatTimeUnit;
import com.bytedance.ies.beat.data.bean.FrequencyExitState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicFragment;
import com.ss.android.ugc.aweme.following.refactor.blocks.MultiIconLabelCellBlock;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABLiveInnerPushAvoidRulesExp;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.IMNotificationManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper;
import com.ss.android.ugc.aweme.im.service.model.LivePushExtraMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserInfoFollowLabel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public class ALambdaS105S1300000_48 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS105S1300000_48 aLambdaS105S1300000_48) {
        String str;
        LyricChooseMusicDataModel lyricChooseMusicDataModelJV = ((LyricChooseMusicFragment) aLambdaS105S1300000_48.l3).JV();
        MusicBuzModel musicBuzModel = (MusicBuzModel) aLambdaS105S1300000_48.l1;
        musicBuzModel.getPresenterDuration();
        boolean zIsAutoLoop = ((LyricChooseMusicFragment) aLambdaS105S1300000_48.l3).HV().isAutoLoop();
        LyricChooseMusicFragment lyricChooseMusicFragment = (LyricChooseMusicFragment) aLambdaS105S1300000_48.l3;
        LyricChooseMusicDataModel.CurMusicFrom curMusicFrom = (LyricChooseMusicDataModel.CurMusicFrom) aLambdaS105S1300000_48.l2;
        lyricChooseMusicFragment.getClass();
        int i = C1DN9.LIZ[curMusicFrom.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "search";
            }
        } else {
            str = "list";
        }
        lyricChooseMusicDataModelJV.al1(musicBuzModel, 0, zIsAutoLoop, str, aLambdaS105S1300000_48.s0);
        FragmentActivity activity = ((LyricChooseMusicFragment) aLambdaS105S1300000_48.l3).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS105S1300000_48 aLambdaS105S1300000_48) {
        String labelClickUrl = ((UserInfoFollowLabel) aLambdaS105S1300000_48.l1).getLabelClickUrl();
        if (labelClickUrl != null && labelClickUrl.length() > 0) {
            Map<Integer, String> map = C19460310y6.LIZ;
            C19460310y6.LJIIZILJ(C1857120yJn.LIZ(((UserInfoFollowLabel) aLambdaS105S1300000_48.l1).getLabelType()), ((User) aLambdaS105S1300000_48.l2).getUid(), aLambdaS105S1300000_48.s0);
            String labelClickUrl2 = ((UserInfoFollowLabel) aLambdaS105S1300000_48.l1).getLabelClickUrl();
            if (labelClickUrl2 != null) {
                MultiIconLabelCellBlock multiIconLabelCellBlock = (MultiIconLabelCellBlock) aLambdaS105S1300000_48.l3;
                SmartRouter.buildRoute(multiIconLabelCellBlock.LIZ.getContext(), multiIconLabelCellBlock.LJIIIZ((User) aLambdaS105S1300000_48.l2, labelClickUrl2, aLambdaS105S1300000_48.s0)).open();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS105S1300000_48 aLambdaS105S1300000_48) {
        String labelClickUrl = ((UserInfoFollowLabel) aLambdaS105S1300000_48.l1).getLabelClickUrl();
        if (labelClickUrl != null && labelClickUrl.length() > 0) {
            Map<Integer, String> map = C19460310y6.LIZ;
            C19460310y6.LJIIZILJ(C1857120yJn.LIZ(((UserInfoFollowLabel) aLambdaS105S1300000_48.l1).getLabelType()), ((User) aLambdaS105S1300000_48.l2).getUid(), aLambdaS105S1300000_48.s0);
            String labelClickUrl2 = ((UserInfoFollowLabel) aLambdaS105S1300000_48.l1).getLabelClickUrl();
            if (labelClickUrl2 != null) {
                UserInfoFollowLabel userInfoFollowLabel = (UserInfoFollowLabel) aLambdaS105S1300000_48.l1;
                MultiIconLabelCellBlock multiIconLabelCellBlock = (MultiIconLabelCellBlock) aLambdaS105S1300000_48.l3;
                User user = (User) aLambdaS105S1300000_48.l2;
                String str = aLambdaS105S1300000_48.s0;
                if (userInfoFollowLabel.getLabelType() == 18) {
                    SmartRouter.buildRoute(multiIconLabelCellBlock.LIZ.getContext(), multiIconLabelCellBlock.LJIIIZ(user, labelClickUrl2, str)).open();
                } else {
                    SmartRouter.buildRoute(multiIconLabelCellBlock.LIZ.getContext(), labelClickUrl2).open();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS105S1300000_48 aLambdaS105S1300000_48) {
        String mid;
        Music music;
        ((BaseMusicListView) aLambdaS105S1300000_48.l3).LJIIJJI(aLambdaS105S1300000_48.s0, (MusicBuzModel) aLambdaS105S1300000_48.l2);
        ((Ref.BooleanRef) aLambdaS105S1300000_48.l1).element = true;
        MusicEditMobParams mMusicEditMobParams = ((BaseMusicListView) aLambdaS105S1300000_48.l3).getMMusicEditMobParams();
        long j = ((BaseMusicListView) aLambdaS105S1300000_48.l3).f11404m;
        MusicBuzModel musicBuzModel = (MusicBuzModel) aLambdaS105S1300000_48.l2;
        if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        C1DSB.LJFF(mMusicEditMobParams, j, true, String.valueOf(mid), String.valueOf(aLambdaS105S1300000_48.s0), false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS105S1300000_48 aLambdaS105S1300000_48) {
        String strLIZ = ((C2242211Cie) aLambdaS105S1300000_48.l2).LIZ();
        if (strLIZ != null && strLIZ.length() > 0) {
            C2241731Chs.LJIIIZ(C1857120yJn.LIZ(((C2242211Cie) aLambdaS105S1300000_48.l2).LJ()), aLambdaS105S1300000_48.s0, (String) ((Ref.ObjectRef) aLambdaS105S1300000_48.l1).element);
            Context context = ((ViewOnClickListenerC2242151CiY) aLambdaS105S1300000_48.l3).itemView.getContext();
            UrlBuilder urlBuilder = new UrlBuilder(((C2242211Cie) aLambdaS105S1300000_48.l2).LIZ());
            urlBuilder.addParam("role", 1);
            urlBuilder.addParam("enter_from", "message");
            SmartRouter.buildRoute(context, urlBuilder.build()).open();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS105S1300000_48 aLambdaS105S1300000_48) {
        String strLIZ = ((C2242211Cie) aLambdaS105S1300000_48.l2).LIZ();
        if (strLIZ != null && strLIZ.length() > 0) {
            C2241731Chs.LJIIIZ(C1857120yJn.LIZ(((C2242211Cie) aLambdaS105S1300000_48.l2).LJ()), aLambdaS105S1300000_48.s0, (String) ((Ref.ObjectRef) aLambdaS105S1300000_48.l1).element);
            String strLIZ2 = ((C2242211Cie) aLambdaS105S1300000_48.l2).LIZ();
            if (strLIZ2 != null) {
                SmartRouter.buildRoute(((ViewOnClickListenerC2242151CiY) aLambdaS105S1300000_48.l3).itemView.getContext(), ViewOnClickListenerC2242151CiY.o2(strLIZ2)).open();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS105S1300000_48 aLambdaS105S1300000_48) {
        String strLIZ = ((C2242211Cie) aLambdaS105S1300000_48.l2).LIZ();
        if (strLIZ != null && strLIZ.length() > 0) {
            C2241731Chs.LJIIIZ(C1857120yJn.LIZ(((C2242211Cie) aLambdaS105S1300000_48.l2).LJ()), aLambdaS105S1300000_48.s0, (String) ((Ref.ObjectRef) aLambdaS105S1300000_48.l1).element);
            String strLIZ2 = ((C2242211Cie) aLambdaS105S1300000_48.l2).LIZ();
            if (strLIZ2 != null) {
                C2242211Cie c2242211Cie = (C2242211Cie) aLambdaS105S1300000_48.l2;
                ViewOnClickListenerC2242151CiY viewOnClickListenerC2242151CiY = (ViewOnClickListenerC2242151CiY) aLambdaS105S1300000_48.l3;
                if (c2242211Cie.LJ() == 18) {
                    SmartRouter.buildRoute(viewOnClickListenerC2242151CiY.itemView.getContext(), ViewOnClickListenerC2242151CiY.o2(strLIZ2)).open();
                } else {
                    SmartRouter.buildRoute(viewOnClickListenerC2242151CiY.itemView.getContext(), strLIZ2).open();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS105S1300000_48 aLambdaS105S1300000_48) {
        final C1D6M c1d6m;
        InterfaceC2254491D5w frequency = (InterfaceC2254491D5w) aLambdaS105S1300000_48.l3;
        String ruleId = aLambdaS105S1300000_48.s0;
        C1D5Q strategy = (C1D5Q) aLambdaS105S1300000_48.l2;
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(aLambdaS105S1300000_48, 38);
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Intrinsics.checkNotNullParameter(ruleId, "ruleId");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        C2254461D5t c2254461D5t = new C2254461D5t(new C2254481D5v(frequency.getId(), frequency.getConfig()));
        c2254461D5t.LIZ = ruleId;
        c2254461D5t.LIZJ = strategy;
        aLambdaS932S0100000_48.invoke(c2254461D5t);
        final C2254471D5u c2254471D5u = new C2254471D5u(c2254461D5t.LJFF, c2254461D5t.LIZ, c2254461D5t.LIZJ, new C2254501D5x(c2254461D5t.LIZLLL, c2254461D5t.LJ.LIZ), c2254461D5t.LIZIZ);
        if (StringsKt__StringsKt.isBlank(c2254461D5t.LIZ)) {
            c2254461D5t.LIZ = c2254461D5t.LIZJ.LIZ;
        }
        if ((!StringsKt__StringsKt.isBlank(c2254471D5u.LIZ.LIZ)) && (!StringsKt__StringsKt.isBlank(c2254461D5t.LIZ)) && (!Intrinsics.areEqual(c2254461D5t.LIZJ, C1D5R.LIZIZ))) {
            C1D5Q c1d5q = c2254471D5u.LIZJ;
            if (c1d5q instanceof C1D5M) {
                final int i = ((C1D5M) c1d5q).LIZIZ;
                c1d6m = new C1D6M(c2254471D5u, i) { // from class: X.1D6G
                    public static final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"days_count", "trigger_time"});
                    public final int LIZJ;

                    @Override // X.C1D69
                    public final boolean isAvailable() {
                        if (LIZJ().getInt("days_count") >= this.LIZJ && !LIZIZ()) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.C1D5L
                    public final void reset() {
                        Iterator<T> it = LIZLLL.iterator();
                        while (it.hasNext()) {
                            LIZJ().remove((String) it.next());
                        }
                    }

                    @Override // X.C1D6M, X.C1D6R
                    public final boolean LIZIZ() {
                        int i2 = LIZJ().getInt("days_count");
                        if (!this.LIZIZ.LIZLLL.LIZIZ && i2 == this.LIZJ && DateUtils.isToday(LIZJ().getLong("trigger_time"))) {
                            return true;
                        }
                        return false;
                    }

                    public final String toString() {
                        int i2 = LIZJ().getInt("days_count");
                        long j = LIZJ().getLong("trigger_time");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("days=");
                        sb.append(i2);
                        sb.append(", triggerTime=");
                        sb.append(j);
                        return StringBuilderCache.release(sb);
                    }

                    @Override // X.C1D5L
                    public final void trigger() {
                        long j = LIZJ().getLong("trigger_time");
                        LIZJ().LIZIZ("trigger_time", C1D6H.LIZIZ());
                        int i2 = LIZJ().getInt("days_count");
                        if (!DateUtils.isToday(j)) {
                            LIZJ().LIZ("days_count", i2 + 1);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c2254471D5u);
                        Intrinsics.checkNotNullParameter(c2254471D5u, "config");
                        this.LIZJ = i;
                    }
                };
            } else if (c1d5q instanceof C1D5N) {
                final int i2 = ((C1D5N) c1d5q).LIZIZ;
                c1d6m = new C1D6M(c2254471D5u, i2) { // from class: X.1D6L
                    public final int LIZJ;

                    @Override // X.C1D5L
                    public final void reset() {
                        LIZJ().remove("count");
                    }

                    @Override // X.C1D69
                    public final boolean isAvailable() {
                        if (LIZJ().getInt("count") < this.LIZJ) {
                            return true;
                        }
                        return false;
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("count=");
                        sb.append(LIZJ().getInt("count"));
                        return StringBuilderCache.release(sb);
                    }

                    @Override // X.C1D5L
                    public final void trigger() {
                        LIZJ().LIZ("count", LIZJ().getInt("count") + 1);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c2254471D5u);
                        Intrinsics.checkNotNullParameter(c2254471D5u, "config");
                        this.LIZJ = i2;
                    }
                };
            } else if (c1d5q instanceof C1D5S) {
                c1d5q.getClass();
                c1d6m = new C1D6M(c2254471D5u) { // from class: X.1D6F
                    public static final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"continuous_days", "trigger_time"});
                    public final int LIZJ;

                    @Override // X.C1D69
                    public final boolean isAvailable() {
                        if (LIZJ().getInt("continuous_days") >= this.LIZJ && !LIZIZ()) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.C1D5L
                    public final void reset() {
                        Iterator<T> it = LIZLLL.iterator();
                        while (it.hasNext()) {
                            LIZJ().remove((String) it.next());
                        }
                    }

                    @Override // X.C1D6M, X.C1D6R
                    public final boolean LIZIZ() {
                        int i3 = LIZJ().getInt("continuous_days");
                        if (!this.LIZIZ.LIZLLL.LIZIZ && i3 == this.LIZJ && DateUtils.isToday(LIZJ().getLong("trigger_time"))) {
                            return true;
                        }
                        return false;
                    }

                    public final String toString() {
                        int i3 = LIZJ().getInt("continuous_days");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("days=");
                        sb.append(i3);
                        sb.append(", trigger_time=");
                        sb.append(LIZJ().getLong("trigger_time"));
                        return StringBuilderCache.release(sb);
                    }

                    @Override // X.C1D5L
                    public final void trigger() {
                        long j = LIZJ().getLong("trigger_time");
                        LIZJ().LIZIZ("trigger_time", C1D6H.LIZIZ());
                        if (!DateUtils.isToday(j)) {
                            int i3 = 1;
                            if (DateUtils.isToday(j + TimeUnit.DAYS.toMillis(1L))) {
                                i3 = 1 + LIZJ().getInt("continuous_days");
                            }
                            LIZJ().LIZ("continuous_days", i3);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c2254471D5u);
                        Intrinsics.checkNotNullParameter(c2254471D5u, "config");
                        this.LIZJ = 0;
                    }
                };
            } else if (c1d5q instanceof C1D5P) {
                C1D5P c1d5p = (C1D5P) c1d5q;
                final int i3 = c1d5p.LIZIZ;
                final long j = c1d5p.LIZJ;
                final BeatTimeUnit beatTimeUnit = c1d5p.LIZLLL;
                c1d6m = new C1D6M(c2254471D5u, i3, j, beatTimeUnit) { // from class: X.1D6D
                    public final int LIZJ;
                    public final long LIZLLL;
                    public final BeatTimeUnit LJ;

                    @Override // X.C1D69
                    public final boolean isAvailable() {
                        throw new IllegalStateException("please use isAvailable(RuleCheckInfo)");
                    }

                    @Override // X.C1D5L
                    public final void reset() {
                        LIZJ().remove("trigger_time_list");
                    }

                    public final String toString() {
                        List<Long> listLJ = LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("totalCount=");
                        sb.append(listLJ.size());
                        sb.append(", first=");
                        sb.append(CollectionsKt___CollectionsKt.firstOrNull((List) listLJ));
                        sb.append(", last=");
                        sb.append(CollectionsKt___CollectionsKt.lastOrNull((List) listLJ));
                        return StringBuilderCache.release(sb);
                    }

                    public final List<Long> LJ() {
                        boolean z;
                        List listListOf;
                        Object objCreateFailure;
                        C1D6K getStringList = LIZJ();
                        Intrinsics.checkNotNullParameter(getStringList, "$this$getStringList");
                        String string = getStringList.getString("trigger_time_list");
                        if (string.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            listListOf = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                        } else {
                            listListOf = CollectionsKt__CollectionsJVMKt.listOf(string);
                        }
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
                        Iterator it = listListOf.iterator();
                        while (it.hasNext()) {
                            try {
                                objCreateFailure = Long.valueOf(Long.parseLong((String) it.next()));
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.bea6.co.rul1.std.CountOfPeriodRule", "getAllRecords", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            arrayList.add(objCreateFailure);
                        }
                        return CollectionsKt___CollectionsKt.filterNotNull(arrayList);
                    }

                    @Override // X.C1D5L
                    public final void trigger() {
                        long jLIZIZ = C1D6H.LIZIZ();
                        List<Long> listLJ = LJ();
                        if (listLJ.size() >= 100000) {
                            ArrayList arrayList = new ArrayList();
                            int i4 = 0;
                            for (Object obj : listLJ) {
                                int i5 = i4 + 1;
                                if (i4 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                ((Number) obj).longValue();
                                if (i4 >= 100) {
                                    arrayList.add(obj);
                                }
                                i4 = i5;
                            }
                            listLJ = arrayList;
                        }
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJ);
                        mutableList.add(Long.valueOf(jLIZIZ));
                        C1D6K storeList = LIZJ();
                        Intrinsics.checkNotNullParameter(storeList, "$this$storeList");
                        storeList.storeString("trigger_time_list", CollectionsKt___CollectionsKt.joinToString$default(mutableList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    }

                    @Override // X.C1D6M, X.C1D6R
                    public final boolean LIZ(C1D6X stateInfo) {
                        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
                        List<Long> listLJ = LJ();
                        long jLIZIZ = C1D6H.LIZIZ();
                        long j2 = stateInfo.LIZ;
                        if (1 <= j2 && jLIZIZ > j2) {
                            List listLIZLLL = LIZLLL(j2, listLJ);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("trigger count before exit=");
                            ArrayList arrayList = (ArrayList) listLIZLLL;
                            sb.append(arrayList.size());
                            sb.append(", maxCount=");
                            sb.append(this.LIZJ);
                            C1D6J.LIZLLL(StringBuilderCache.release(sb));
                            if (arrayList.size() >= this.LIZJ) {
                                return false;
                            }
                        }
                        if (((ArrayList) LIZLLL(jLIZIZ, listLJ)).size() >= this.LIZJ) {
                            return false;
                        }
                        return true;
                    }

                    public final List LIZLLL(long j2, List list) {
                        long jLIZJ;
                        long j3 = this.LIZLLL;
                        BeatTimeUnit unit = this.LJ;
                        Intrinsics.checkNotNullParameter(unit, "unit");
                        if (unit.isTimeDiff$beat_release()) {
                            jLIZJ = j2 - C1D6H.LIZLLL(unit).toMillis(j3);
                        } else {
                            jLIZJ = C1D6H.LIZJ(j2 - TimeUnit.DAYS.toMillis(Math.max(j3 - 1, 0L)));
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            long jLongValue = ((Number) obj).longValue();
                            if (jLIZJ <= jLongValue && j2 >= jLongValue) {
                                arrayList.add(obj);
                            }
                        }
                        return arrayList;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c2254471D5u);
                        Intrinsics.checkNotNullParameter(c2254471D5u, "config");
                        Intrinsics.checkNotNullParameter(beatTimeUnit, "timeUnit");
                        this.LIZJ = i3;
                        this.LIZLLL = j;
                        this.LJ = beatTimeUnit;
                    }
                };
            } else {
                c1d6m = new C1D6M(c2254471D5u) { // from class: X.1D6P
                    public final String toString() {
                        return "empty_rule";
                    }

                    @Override // X.C1D5L
                    public final void reset() {
                        C1D6J.LJ(this.LIZIZ, "empty rule, reset");
                    }

                    @Override // X.C1D5L
                    public final void trigger() {
                        C1D6J.LJ(this.LIZIZ, "empty rule, trigger");
                    }

                    @Override // X.C1D69
                    public final boolean isAvailable() {
                        C1D6J.LJ(this.LIZIZ, "empty rule, isAvailable=false");
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c2254471D5u);
                        Intrinsics.checkNotNullParameter(c2254471D5u, "rConfig");
                    }
                };
            }
            return new C1D5L(c2254471D5u, c1d6m) { // from class: X.1D6E
                public final C1D6I LIZ;
                public final C2254471D5u LIZIZ;
                public final C1D6R LIZJ;

                public final C1D6K LIZLLL() {
                    return this.LIZ.LIZ();
                }

                @Override // X.C1D5L
                public final void reset() {
                    C1D6J.LIZJ(this.LIZIZ, "reset rule data");
                    LIZLLL().remove("exit_start_time");
                    LIZLLL().remove("exit_trigger_time");
                    this.LIZJ.reset();
                }

                public final int LIZJ() {
                    if (!this.LIZJ.LIZ(new C1D6X(LIZLLL().getLong("exit_start_time")))) {
                        return 2;
                    }
                    if (!this.LIZIZ.LIZLLL.LIZIZ && this.LIZJ.LIZIZ()) {
                        return 1;
                    }
                    return 0;
                }

                public final String toString() {
                    String str;
                    long j2 = LIZLLL().getLong("exit_start_time");
                    long j3 = LIZLLL().getLong("exit_trigger_time");
                    C1D6V c1d6v = FrequencyExitState.Companion;
                    int iLIZJ = LIZJ();
                    c1d6v.getClass();
                    if (iLIZJ != 0) {
                        if (iLIZJ != 1) {
                            if (iLIZJ != 2) {
                                str = "";
                            } else {
                                str = "exit";
                            }
                        } else {
                            str = "wait_exit";
                        }
                    } else {
                        str = "no_exit";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exit: state=");
                    sb.append(str);
                    sb.append(", triggerTime=");
                    sb.append(j3);
                    sb.append(", startTime=");
                    sb.append(j2);
                    sb.append(",\nruleState: ");
                    sb.append(this.LIZJ.toString());
                    return StringBuilderCache.release(sb);
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
                @Override // X.C1D69
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean isAvailable() {
                    /*
                        r13 = this;
                        X.1D6R r3 = r13.LIZJ
                        X.1D6K r0 = r13.LIZLLL()
                        java.lang.String r7 = "exit_start_time"
                        long r1 = r0.getLong(r7)
                        X.1D6X r0 = new X.1D6X
                        r0.<init>(r1)
                        boolean r12 = r3.LIZ(r0)
                        X.1D6K r0 = r13.LIZLLL()
                        long r3 = r0.getLong(r7)
                        X.1D6K r0 = r13.LIZLLL()
                        java.lang.String r6 = "exit_trigger_time"
                        long r1 = r0.getLong(r6)
                        r10 = 0
                        int r0 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
                        if (r0 <= 0) goto L3d
                        int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
                        if (r0 <= 0) goto L3d
                        long r8 = X.C1D6H.LIZIZ()
                        int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
                        if (r0 > 0) goto L83
                        int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
                        if (r0 <= 0) goto L83
                    L3d:
                        r5 = 0
                    L3e:
                        if (r12 != 0) goto L7f
                        if (r5 == 0) goto L7f
                        r8 = 0
                    L43:
                        X.1D6K r0 = r13.LIZLLL()
                        long r3 = r0.getLong(r7)
                        X.1D6K r0 = r13.LIZLLL()
                        long r1 = r0.getLong(r6)
                        int r0 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
                        if (r0 > 0) goto L5b
                        int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
                        if (r0 <= 0) goto L67
                    L5b:
                        if (r5 != 0) goto L67
                        X.1D5u r1 = r13.LIZIZ
                        java.lang.String r0 = "exit expired, reset"
                        X.C1D6J.LIZJ(r1, r0)
                        r13.reset()
                    L67:
                        if (r8 != 0) goto L7e
                        X.1D5u r2 = r13.LIZIZ
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "rule not available, isExiting="
                        r1.append(r0)
                        r1.append(r5)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        X.C1D6J.LJ(r2, r0)
                    L7e:
                        return r8
                    L7f:
                        r8 = 1
                        if (r12 != 0) goto L67
                        goto L43
                    L83:
                        X.1D5u r0 = r13.LIZIZ
                        X.1D5x r0 = r0.LIZLLL
                        X.1D5p r5 = r0.LIZ
                        boolean r0 = r5 instanceof X.C2254431D5q
                        if (r0 == 0) goto L9d
                        X.1D5q r5 = (X.C2254431D5q) r5
                        long r1 = r5.LIZ
                        com.bytedance.ies.beat.api.BeatTimeUnit r0 = r5.LIZIZ
                        long r1 = X.C1D6H.LIZ(r3, r1, r0)
                        int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                        if (r0 >= 0) goto L3d
                    L9b:
                        r5 = 1
                        goto L3e
                    L9d:
                        boolean r0 = r5 instanceof X.C2254411D5o
                        if (r0 != 0) goto L9b
                        kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
                        r0.<init>()
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1D6E.isAvailable():boolean");
                }

                @Override // X.C1D5L
                public final void trigger() {
                    Pair pair;
                    if (!isAvailable()) {
                        C1D6J.LJ(this.LIZIZ, "trigger skip, isNotAvailable");
                        return;
                    }
                    C2254471D5u c2254471D5u2 = this.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("before trigger, ");
                    sb.append(toString());
                    C1D6J.LIZJ(c2254471D5u2, StringBuilderCache.release(sb));
                    this.LIZJ.trigger();
                    long jLIZIZ = C1D6H.LIZIZ();
                    int iLIZJ = LIZJ();
                    if (iLIZJ != 1) {
                        if (iLIZJ != 2) {
                            pair = TuplesKt.to(0L, 0L);
                        } else {
                            pair = TuplesKt.to(Long.valueOf(jLIZIZ), Long.valueOf(jLIZIZ));
                        }
                    } else {
                        pair = TuplesKt.to(Long.valueOf(jLIZIZ), Long.valueOf(C1D6H.LIZ(jLIZIZ, 1L, BeatTimeUnit.CALENDAR_DAY)));
                    }
                    long jLongValue = ((Number) pair.getFirst()).longValue();
                    LIZLLL().LIZIZ("exit_start_time", ((Number) pair.getSecond()).longValue());
                    LIZLLL().LIZIZ("exit_trigger_time", jLongValue);
                    C2254471D5u c2254471D5u3 = this.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("after trigger, ");
                    sb2.append(toString());
                    C1D6J.LIZJ(c2254471D5u3, StringBuilderCache.release(sb2));
                    C1D6H.LJ();
                }

                {
                    Intrinsics.checkNotNullParameter(c2254471D5u, "config");
                    Intrinsics.checkNotNullParameter(c1d6m, "srcRule");
                    this.LIZIZ = c2254471D5u;
                    this.LIZJ = c1d6m;
                    this.LIZ = new C1D6I(c2254471D5u);
                }
            };
        }
        C1D6J.LIZ(C1D6J.LJFF(c2254471D5u, "create rule error"));
        return new C1D6M(c2254471D5u) { // from class: X.1D6P
            public final String toString() {
                return "empty_rule";
            }

            @Override // X.C1D5L
            public final void reset() {
                C1D6J.LJ(this.LIZIZ, "empty rule, reset");
            }

            @Override // X.C1D5L
            public final void trigger() {
                C1D6J.LJ(this.LIZIZ, "empty rule, trigger");
            }

            @Override // X.C1D69
            public final boolean isAvailable() {
                C1D6J.LJ(this.LIZIZ, "empty rule, isAvailable=false");
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c2254471D5u);
                Intrinsics.checkNotNullParameter(c2254471D5u, "rConfig");
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS105S1300000_48 aLambdaS105S1300000_48) {
        if (ABLiveInnerPushAvoidRulesExp.LIZ()) {
            return ((LiveInnerPushHandler) aLambdaS105S1300000_48.l3).isEnableToDisplayLivePush((InnerPushMessage) aLambdaS105S1300000_48.l2);
        }
        LivePushExtraMessage livePushExtraMessage = (LivePushExtraMessage) ((Ref.ObjectRef) aLambdaS105S1300000_48.l1).element;
        String itemType = null;
        if (livePushExtraMessage != null) {
            itemType = livePushExtraMessage.getItemType();
        }
        if (Intrinsics.areEqual(itemType, "anchor_reminder")) {
            if (LiveInnerPushHelper.LJII(LiveInnerPushHelper.LIZ, true, false, (InnerPushMessage) aLambdaS105S1300000_48.l2, 2)) {
                return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
            }
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "live_rule");
        }
        LivePushExtraMessage livePushExtraMessage2 = (LivePushExtraMessage) ((Ref.ObjectRef) aLambdaS105S1300000_48.l1).element;
        if (livePushExtraMessage2 != null && livePushExtraMessage2.getIsPaidLive() == 0) {
            if (LiveInnerPushHelper.LJII(LiveInnerPushHelper.LIZ, false, true, (InnerPushMessage) aLambdaS105S1300000_48.l2, 1)) {
                return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
            }
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "live_rule");
        }
        IMNotificationManager iMNotificationManager = IMNotificationManager.LIZJ;
        String str = aLambdaS105S1300000_48.s0;
        iMNotificationManager.getClass();
        if (IMNotificationManager.LIZ(str)) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        LiveInnerPushHelper liveInnerPushHelper = LiveInnerPushHelper.LIZ;
        InnerPushMessage innerPushMessage = (InnerPushMessage) aLambdaS105S1300000_48.l2;
        liveInnerPushHelper.getClass();
        LiveInnerPushHelper.LJI(innerPushMessage);
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "live_rule");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS105S1300000_48 aLambdaS105S1300000_48) {
        String mid;
        String mid2;
        UrlModel playUrl;
        Music music;
        MusicBuzModel musicBuzModel = (MusicBuzModel) aLambdaS105S1300000_48.l2;
        if (musicBuzModel != null) {
            BaseMusicListView baseMusicListView = (BaseMusicListView) aLambdaS105S1300000_48.l3;
            Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS105S1300000_48.l1;
            String str = aLambdaS105S1300000_48.s0;
            boolean z = booleanRef.element;
            new Exception(str);
            MusicBuzModel nextPlayMusic = baseMusicListView.getNextPlayMusic();
            String strLIZJ = null;
            if (nextPlayMusic != null && (music = nextPlayMusic.getMusic()) != null) {
                mid = music.getMid();
            } else {
                mid = null;
            }
            if (Intrinsics.areEqual(mid, musicBuzModel.getMusic().getMid())) {
                C1DTM adapter = baseMusicListView.getAdapter();
                if (adapter != null) {
                    adapter.LLLLLJIL();
                }
                int currentIndex = baseMusicListView.getCurrentIndex();
                C1DTM adapter2 = baseMusicListView.getAdapter();
                if (adapter2 != null) {
                    adapter2.LLLLLLL(currentIndex, false);
                }
                baseMusicListView.LIZIZ(false);
            }
            String str2 = baseMusicListView.k;
            if (str2 != null && str2.equals(musicBuzModel.getMusic().getMid())) {
                if (z) {
                    MusicEditMobParams musicEditMobParams = baseMusicListView.w;
                    String strValueOf = String.valueOf(musicBuzModel.getMusic().getMid());
                    UrlModel playUrl2 = musicBuzModel.getMusic().getPlayUrl();
                    if (playUrl2 != null) {
                        strLIZJ = C2259911DQs.LIZJ(playUrl2);
                    }
                    C1DSB.LJFF(musicEditMobParams, -1L, false, strValueOf, String.valueOf(strLIZJ), false);
                } else {
                    MusicEditMobParams musicEditMobParams2 = baseMusicListView.w;
                    Music music2 = musicBuzModel.getMusic();
                    if (music2 != null) {
                        mid2 = music2.getMid();
                    } else {
                        mid2 = null;
                    }
                    String strValueOf2 = String.valueOf(mid2);
                    Music music3 = musicBuzModel.getMusic();
                    if (music3 != null && (playUrl = music3.getPlayUrl()) != null) {
                        strLIZJ = C2259911DQs.LIZJ(playUrl);
                    }
                    C1DSB.LJ(musicEditMobParams2, -1L, false, true, strValueOf2, String.valueOf(strLIZJ));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S1300000_48(UserInfoFollowLabel userInfoFollowLabel, User user, String str, MultiIconLabelCellBlock multiIconLabelCellBlock, int i) {
        super(0);
        this.$t = i;
        this.l1 = userInfoFollowLabel;
        this.l2 = user;
        this.s0 = str;
        this.l3 = multiIconLabelCellBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS105S1300000_48(C2242211Cie c2242211Cie, C2242211Cie c2242211Cie2, String str, Ref.ObjectRef<String> objectRef, ViewOnClickListenerC2242151CiY viewOnClickListenerC2242151CiY) {
        super(0);
        this.$t = viewOnClickListenerC2242151CiY;
        this.l2 = c2242211Cie;
        this.s0 = c2242211Cie2;
        this.l1 = str;
        this.l3 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS105S1300000_48(LiveInnerPushHandler liveInnerPushHandler, LiveInnerPushHandler liveInnerPushHandler2, InnerPushMessage innerPushMessage, Ref.ObjectRef<LivePushExtraMessage> objectRef, String str) {
        super(0);
        this.$t = str;
        this.l3 = liveInnerPushHandler;
        this.l2 = liveInnerPushHandler2;
        this.l1 = innerPushMessage;
        this.s0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S1300000_48(InterfaceC2254491D5w interfaceC2254491D5w, String str, C1D5Q c1d5q, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l3 = interfaceC2254491D5w;
        this.s0 = str;
        this.l2 = c1d5q;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S1300000_48(LyricChooseMusicFragment lyricChooseMusicFragment, MusicBuzModel musicBuzModel, LyricChooseMusicDataModel.CurMusicFrom curMusicFrom, String str, int i) {
        super(0);
        this.$t = i;
        this.l3 = lyricChooseMusicFragment;
        this.l1 = musicBuzModel;
        this.l2 = curMusicFrom;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS105S1300000_48(BaseMusicListView baseMusicListView, BaseMusicListView<C1DTM> baseMusicListView2, String str, MusicBuzModel musicBuzModel, Ref.BooleanRef booleanRef) {
        super(0);
        this.$t = booleanRef;
        this.l3 = baseMusicListView;
        this.s0 = baseMusicListView2;
        this.l2 = str;
        this.l1 = musicBuzModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS105S1300000_48(MusicBuzModel musicBuzModel, MusicBuzModel musicBuzModel2, BaseMusicListView<C1DTM> baseMusicListView, Ref.BooleanRef booleanRef, String str) {
        super(0);
        this.$t = str;
        this.l2 = musicBuzModel;
        this.l3 = musicBuzModel2;
        this.l1 = baseMusicListView;
        this.s0 = booleanRef;
    }
}
