package com.ss.android.ugc.aweme.closefriends.notes;

import X.AbstractC1407010mbo;
import X.C0UV9;
import X.C1233390i5m;
import X.C1400450mRE;
import X.C1402410mUO;
import X.C1402430mUQ;
import X.C1406460mav;
import X.C1406970mbk;
import X.C1406990mbm;
import X.C1407000mbn;
import X.C1407050mbs;
import X.C1409240mfP;
import X.C1422950n1W;
import X.C1490240om3;
import X.C1534050pui;
import X.C1674520tZH;
import X.C1789000wXv;
import X.C19DQ;
import X.C1HHU;
import X.C1HHW;
import X.C1HHY;
import X.C20693215rT;
import X.C21629519e6;
import X.C2359311HHa;
import X.C8284035j;
import X.C958870ax0;
import X.InterfaceC1406930mbg;
import X.InterfaceC1853080yDH;
import X.InterfaceC2207908eA;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import androidx.core.util.Pair;
import bolts.Continuation;
import bolts.Task;
import bytekn.foundation.logger.Log;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentReachTrackMonitor;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.notes.bubble.StrategyID;
import com.ss.android.ugc.aweme.closefriends.notes.presenter.MomentNotesReadPresenter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.api.FeedActionApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.usercenter.model.NotesType;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentNotesServiceImpl implements IMomentNotesService {
    public static volatile MomentNotesServiceImpl LIZ;

    public static MomentNotesServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MomentNotesServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MomentNotesServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final boolean LJI() {
        return C1HHW.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final Map<String, NotesInfo> wc() {
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        return NotesDataCenter.LIZIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final boolean Kc() {
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        NotesDataRepository<NotesInfo> notesDataRepository = NotesDataCenter.LIZIZ;
        if ((!notesDataRepository.LIZJ().isEmpty()) || (!notesDataRepository.LIZIZ().isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Cc() {
        Keva keva = C1233390i5m.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva2 = C1233390i5m.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recent_click_");
        sb.append(AccountProxyService.userService().getCurUserId());
        keva2.storeLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
        C1HHW.LIZ.onNext(new C1HHU(null, StrategyID.COLOR_RING, 9));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final boolean Gc(View view) {
        return view instanceof InterfaceC2207908eA;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final String LIZ(Aweme aweme) {
        return C1402410mUO.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Bc(C1406970mbk l) {
        Intrinsics.checkNotNullParameter(l, "l");
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        NotesDataCenter.LIZ.add(l);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Oc(C1406970mbk l) {
        Intrinsics.checkNotNullParameter(l, "l");
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        NotesDataCenter.LIZ.remove(l);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void yc(C20693215rT params) {
        Intrinsics.checkNotNullParameter(params, "params");
        MomentNotesReadPresenter.LIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Hc(final IMContact user) {
        Intrinsics.checkNotNullParameter(user, "user");
        C1400450mRE.LIZ.getClass();
        final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.0tZO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1400450mRE c1400450mRE = C1400450mRE.LIZ;
                    Activity activity = currentActivity;
                    IMContact iMContact = user;
                    c1400450mRE.getClass();
                    DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                    DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.10Sd
                        {
                            BrandService brandService = BrandService.INSTANCE;
                            brandService.getClass();
                            brandService.getString("文字{social_brand}私信回复", BrandService.LIZIZ);
                        }
                    });
                    builder.setLeftTextAttrs(new ALambdaS475S0200000_2(activity, iMContact, 18));
                    builder.setRightTextAttrs(new ALambdaS236S0300000_13(activity, builder, iMContact, 10));
                    builder.setLeftIconAttrs(new ALambdaS908S0100000_24(activity, 117));
                    builder.setRightIconAttrs(new ALambdaS885S0100000_1(activity, 85));
                    builder.setAutoSwitchDayNight(true);
                    DuxPopupNotice duxPopupNoticeBuild = builder.build();
                    if (duxPopupNoticeBuild != null) {
                        duxPopupNoticeBuild.show();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Jc(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("fail_reason", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notes_send_message_fail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "notesSendMessageFail", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Qc(Aweme aweme) {
        C1402430mUQ c1402430mUQ = new C1402430mUQ();
        c1402430mUQ.LIZ = aweme;
        C1402410mUO.LJIILIIL(c1402430mUQ, "notes_cell", null, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void LJIIL(List<C958870ax0> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        PublishSubject<C1HHU> publishSubject = C1HHW.LIZ;
        C1HHW.LIZLLL = list;
        Iterator<T> it = C1HHW.LIZIZ.iterator();
        while (it.hasNext()) {
            ((C1HHY) it.next()).LIZ(new C0UV9(C1HHW.LIZLLL));
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Lc(IMomentPublishModel publishModel) {
        String fakeId;
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        NotesDataRepository<NotesInfo> notesDataRepository = NotesDataCenter.LIZIZ;
        Intrinsics.checkNotNull(curUserId);
        NotesInfo notesInfoLIZ = notesDataRepository.LIZ(curUserId);
        if (notesInfoLIZ != null) {
            fakeId = notesInfoLIZ.getFakeId();
        } else {
            fakeId = null;
        }
        if (TextUtils.equals(fakeId, C1409240mfP.LIZ(publishModel.getPublishId()))) {
            NotesDataCenter.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Mc(Aweme aweme) {
        String itemId;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        NotesDataRepository<NotesInfo> notesDataRepository = NotesDataCenter.LIZIZ;
        Intrinsics.checkNotNull(curUserId);
        NotesInfo notesInfoLIZ = notesDataRepository.LIZ(curUserId);
        if (notesInfoLIZ != null) {
            itemId = notesInfoLIZ.getItemId();
        } else {
            itemId = null;
        }
        if (TextUtils.equals(itemId, aweme.getAid())) {
            NotesDataCenter.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final C1407000mbn Nc(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        NotesInfo notesInfoLJI = null;
        if (!NotesDataCenter.LJ) {
            return new C1407000mbn((NotesInfo) null, true);
        }
        if (TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
            return new C1407000mbn(NotesDataCenter.LIZIZ(uid), 2);
        }
        NotesInfo notesInfoLIZ = NotesDataCenter.LIZIZ.LIZ(uid);
        if (notesInfoLIZ != null) {
            notesInfoLJI = NotesDataCenter.LJI(notesInfoLIZ, uid);
        }
        return new C1407000mbn(notesInfoLJI, 2);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Rc(Aweme aweme) {
        String str;
        if (aweme != null) {
            boolean zLJJJJLL = C21629519e6.LJJJJLL(aweme);
            C1402430mUQ c1402430mUQ = new C1402430mUQ();
            c1402430mUQ.LIZ = aweme;
            if (zLJJJJLL) {
                str = "my_notes_cell";
            } else {
                str = "notes_cell";
            }
            C1402410mUO.LJIIJJI(c1402430mUQ, "", zLJJJJLL ? 1 : 0, str, false, null, null, false);
            C1402410mUO.LJIILLIIL(aweme, null, null, "0", 14);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Ac(Map<String, NotesInfo> notesInfo) {
        Object next;
        Intrinsics.checkNotNullParameter(notesInfo, "notesInfo");
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        ConcurrentHashMap<String, NotesInfo> origin = NotesDataCenter.LIZIZ.LIZJ();
        Intrinsics.checkNotNullParameter(origin, "origin");
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, NotesInfo> entry : origin.entrySet()) {
            if (true ^ notesInfo.containsKey(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            C1490240om3.LIZ(arrayList, (Map.Entry) it.next(), UpdateOpType.DELETE);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) notesInfo;
        for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
            if (!origin.containsKey(entry2.getKey())) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        Iterator it2 = linkedHashMap2.entrySet().iterator();
        while (it2.hasNext()) {
            C1490240om3.LIZ(arrayList, (Map.Entry) it2.next(), UpdateOpType.ADD);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            if (origin.containsKey(entry3.getKey())) {
                linkedHashMap4.put(entry3.getKey(), entry3.getValue());
            }
        }
        Iterator it3 = linkedHashMap4.entrySet().iterator();
        while (true) {
            String itemId = null;
            if (!it3.hasNext()) {
                break;
            }
            Map.Entry entry4 = (Map.Entry) it3.next();
            String itemId2 = ((NotesInfo) entry4.getValue()).getItemId();
            NotesInfo notesInfo2 = origin.get(entry4.getKey());
            if (notesInfo2 != null) {
                itemId = notesInfo2.getItemId();
            }
            if (!Intrinsics.areEqual(itemId2, itemId)) {
                C1490240om3.LIZ(arrayList, entry4, UpdateOpType.UPDATE);
            }
        }
        NotesDataRepository<NotesInfo> notesDataRepository = NotesDataCenter.LIZIZ;
        notesDataRepository.getClass();
        notesDataRepository.LIZJ().clear();
        notesDataRepository.LIZJ().putAll(notesInfo);
        for (AbstractC1407010mbo abstractC1407010mbo : NotesDataCenter.LIZ) {
            String str = abstractC1407010mbo.LIZ;
            if (Intrinsics.areEqual(str, AccountProxyService.userService().getCurUserId())) {
                if (!notesInfo.isEmpty()) {
                    Iterator it4 = linkedHashMap3.entrySet().iterator();
                    while (it4.hasNext()) {
                        if (Intrinsics.areEqual(((Map.Entry) it4.next()).getKey(), str)) {
                        }
                    }
                }
                abstractC1407010mbo.LIZ(new C1406990mbm(str, (NotesInfo) null, UpdateOpType.DELETE, 6));
            }
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (it5.hasNext()) {
                    next = it5.next();
                    if (Intrinsics.areEqual(((C1406990mbm) next).LIZ, abstractC1407010mbo.LIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1406990mbm c1406990mbm = (C1406990mbm) next;
            if (c1406990mbm != null) {
                abstractC1407010mbo.LIZ(c1406990mbm);
            }
        }
        if (!NotesDataCenter.LJ) {
            NotesDataCenter.LJ = true;
        }
        Map<String, C1789000wXv> map = MomentReachTrackMonitor.LIZ;
        MomentReachTrackMonitor.LIZJ("bubble");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update by im: ");
        sb.append(notesInfo);
        ALog.i("NotesDataCenter", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Dc(final C1674520tZH params) {
        String str;
        String str2;
        String str3;
        Integer numValueOf;
        User author;
        Intrinsics.checkNotNullParameter(params, "params");
        C1422950n1W.LIZ.getClass();
        View view = params.LIZ;
        final boolean z = params.LIZIZ;
        final String str4 = params.LIZJ;
        final Function1<Boolean, Unit> function1 = params.LJIIIIZZ;
        final Function2<Boolean, Integer, Unit> function2 = params.LJIIIZ;
        if ((str4 != null && str4.length() == 0) || NoDoubleClickUtils.LIZ(view, 500L) || C1422950n1W.LIZIZ.contains(str4)) {
            return;
        }
        MomentUtilsInnerKt.LJIILIIL();
        if (!NetworkUtils.isNetworkAvailable(view.getContext())) {
            DmtToast.makeNeutralToast(view.getContext(), R.string.__res_0x7f112e40).show();
            return;
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1、start digg aid = ");
        sb.append(str4);
        sb.append(", isDiggBefore = ");
        sb.append(z);
        log.d("MomentNotesDigg", StringBuilderCache.release(sb));
        final boolean z2 = !z;
        function1.invoke(Boolean.valueOf(z2));
        if (str4 != null) {
            C1407050mbs.LIZIZ.xc(params.LIZLLL, str4, z2);
        }
        C1422950n1W.LIZIZ.add(str4);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("2、update digg aid = ");
        sb2.append(str4);
        sb2.append(", isDiggAction = ");
        sb2.append(z2);
        log.d("MomentNotesDigg", StringBuilderCache.release(sb2));
        Task.callInBackground(new Callable() { // from class: X.0nCT
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str5 = str4;
                C1422950n1W c1422950n1W = C1422950n1W.LIZ;
                boolean z3 = z2;
                c1422950n1W.getClass();
                return FeedActionApi.LJFF(str5, z3 ? 1 : 0, 20220301, "", 0, 0, "", null, null, null);
            }
        }).continueWith(new Continuation() { // from class: X.0mbr
            /* JADX WARN: Multi-variable type inference failed */
            @Override // bolts.Continuation
            public final Object then(Task task) {
                Pair pair = (Pair) task.getResult();
                if (task.isCompleted() && pair != null) {
                    C1422950n1W.LIZIZ.remove(str4);
                    C1422950n1W.LIZ.getClass();
                    IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                    String str5 = (String) pair.first;
                    S second = pair.second;
                    Intrinsics.checkNotNullExpressionValue(second, "second");
                    iAwemeServiceLJIJI.LIZJ(((Number) second).intValue(), str5);
                    EventBusWrapper.post(new C21629419e5(13, pair.first));
                    Function2<Boolean, Integer, Unit> function22 = function2;
                    if (function22 != null) {
                        Boolean bool = Boolean.TRUE;
                        S second2 = pair.second;
                        Intrinsics.checkNotNullExpressionValue(second2, "second");
                        function22.invoke(bool, second2);
                    }
                    Log log2 = Log.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("3、request digg success aid = ");
                    sb3.append((String) pair.first);
                    log2.d("MomentNotesDigg", StringBuilderCache.release(sb3));
                } else {
                    C1422950n1W.LIZIZ.remove(str4);
                    function1.invoke(Boolean.valueOf(z));
                    String str6 = str4;
                    if (str6 != null) {
                        C1674520tZH c1674520tZH = params;
                        C1407050mbs.LIZIZ.xc(c1674520tZH.LIZLLL, str6, z);
                    }
                    Log log3 = Log.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("4、request digg error aid = ");
                    sb4.append(str4);
                    log3.d("MomentNotesDigg", StringBuilderCache.release(sb4));
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
        if (z2) {
            str = "moment_like";
        } else {
            str = "moment_like_cancel";
        }
        Integer num = params.LJFF;
        NotesType notesType = NotesType.TYPE_AUDIO;
        int value = notesType.getValue();
        String str5 = "notes";
        if (num != null && num.intValue() == value) {
            str2 = "voice";
        } else {
            str2 = "notes";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("to_user_id", params.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("aweme_type", 122);
        eventMapBuilderNewBuilder.appendParam("group_id", str4);
        eventMapBuilderNewBuilder.appendParam("moment_type", str2);
        eventMapBuilderNewBuilder.appendParam("close_friends_relation_tag", C1402410mUO.LIZ(params.LIZLLL));
        eventMapBuilderNewBuilder.appendParam("enter_from", "notes_cell");
        eventMapBuilderNewBuilder.appendParam("like_method", MiPushMessage.KEY_CONTENT);
        eventMapBuilderNewBuilder.appendParam("privacy_status", C1402410mUO.LIZLLL(params.LJII));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "sendMomentLikeMob", "(Ljava/lang/String;ZLcom/ss/android/ugc/aweme/closefriends/notes/MomentNotesDiggParams;)V", "0");
        Integer num2 = params.LJFF;
        int value2 = notesType.getValue();
        if (num2 != null && num2.intValue() == value2) {
            str5 = "voice";
        }
        if (z2) {
            str3 = "like";
        } else {
            str3 = "like_cancel";
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "close_friends_moment");
        eventMapBuilderNewBuilder2.appendParam("enter_method", "click_like");
        eventMapBuilderNewBuilder2.appendParam("aweme_type", 122);
        eventMapBuilderNewBuilder2.appendParam("to_mode", 0);
        eventMapBuilderNewBuilder2.appendParam("group_id", str4);
        eventMapBuilderNewBuilder2.appendParam("author_id", params.LIZLLL);
        eventMapBuilderNewBuilder2.appendParam("moment_type", str5);
        Aweme aweme = params.LJII;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            numValueOf = Integer.valueOf(author.getFollowStatus());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder2.appendParam("relation_tag", numValueOf);
        eventMapBuilderNewBuilder2.appendParam("pic_frame", "square");
        String str6 = params.LJ;
        if (str6 == null) {
            str6 = "";
        }
        eventMapBuilderNewBuilder2.appendParam("like_cnt", str6);
        eventMapBuilderNewBuilder2.appendParam("content_source", "shoot");
        eventMapBuilderNewBuilder2.appendParam("moment_privacy_status", C1402410mUO.LIZJ(params.LJII));
        eventMapBuilderNewBuilder2.appendParam("is_mask", "0");
        if (C8284035j.LIZ()) {
            eventMapBuilderNewBuilder2.appendParam("close_friends_relation_tag", C1402410mUO.LIZ(params.LIZLLL));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "sendDiggMob", "(Ljava/lang/String;ZLcom/ss/android/ugc/aweme/closefriends/notes/MomentNotesDiggParams;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final InterfaceC1406930mbg Fc(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1406460mav(viewStub, context);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final String Pc(long j, Context context) {
        return MomentUtilsInnerKt.LIZJ(context, j, false, false, 0L);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final InterfaceC1853080yDH zc(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C2359311HHa(viewStub, context);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Ec(Boolean bool, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "notes_cell");
        eventMapBuilderNewBuilder.appendParam("to_user_id", str);
        eventMapBuilderNewBuilder.appendParam("close_friends_relation_tag", C1402410mUO.LIZ(str));
        eventMapBuilderNewBuilder.appendParam("is_preload_success", bool);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notes_send_message_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "notesSendMessageShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final boolean Ic(String uid, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        if (str == null) {
            str = "";
        }
        C1534050pui c1534050pui = NotesDataCenter.LIZLLL;
        c1534050pui.getClass();
        ConcurrentHashSet<String> concurrentHashSet = c1534050pui.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uid);
        sb.append(str);
        if (concurrentHashSet.contains(StringBuilderCache.release(sb))) {
            return false;
        }
        ConcurrentHashSet<String> concurrentHashSet2 = c1534050pui.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(uid);
        sb2.append(str);
        concurrentHashSet2.add(StringBuilderCache.release(sb2));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void Sc(Activity activity, IMomentPublishModel iMomentPublishModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, C19DQ.LIZIZ);
        builder.setLeftTextAttrs(new ALambdaS885S0100000_1(activity, 84));
        builder.setRightTextAttrs(new ALambdaS236S0300000_13(activity, builder, iMomentPublishModel, 9));
        builder.setLeftIconAttrs(AFLambdaS353S0000000_1.get$arr$(117));
        builder.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(118));
        builder.setAutoSwitchDayNight(true);
        builder.build().show();
        TrackerAttributionWrapper.LIZLLL("snackbar_popup", "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "mobSnackbarShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.notes.IMomentNotesService
    public final void xc(String uid, String aid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(aid, "aid");
        NotesDataCenter.LJ(uid, aid, z);
    }
}
