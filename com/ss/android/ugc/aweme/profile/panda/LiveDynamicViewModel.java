package com.ss.android.ugc.aweme.profile.panda;

import X.C11AB;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class LiveDynamicViewModel {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public Disposable LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public C11AB LJ;
    public boolean LJII;
    public User LJIIJJI;
    public boolean LJIILIIL;
    public long LJIILJJIL;
    public List<Integer> LJIILL;
    public final NextLiveData<Boolean> LJFF = new NextLiveData<>();
    public final NextLiveData<Boolean> LJI = new NextLiveData<>();
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";
    public String LJIIJ = "";
    public int LJIIL = 1;

    public final void LIZJ() throws JSONException, NumberFormatException {
        EventMapBuilder eventMapBuilderLIZIZ = LIZIZ();
        eventMapBuilderLIZIZ.appendParam("is_able_click", this.LJIIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_card_show", eventMapBuilderLIZIZ.builder(), "com.ss.android.ugc.aweme.profile.panda.LiveDynamicViewModel", "com.ss.android.ugc.aweme.profile.panda.LiveDynamicViewModel", "mobCardShow", "()V", "0");
    }

    public final void LIZLLL() {
        this.LJII = false;
        if (this.LIZIZ) {
            this.LJI.postValue(Boolean.TRUE);
        } else {
            this.LJI.postValue(Boolean.FALSE);
        }
    }

    public final void LIZ() {
        this.LJII = false;
        boolean z = !this.LIZIZ;
        this.LIZIZ = z;
        if (z) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_card_click_success", LIZIZ().builder(), "com.ss.android.ugc.aweme.profile.panda.LiveDynamicViewModel", "com.ss.android.ugc.aweme.profile.panda.LiveDynamicViewModel", "mobClickSuccess", "()V", "0");
            this.LJFF.postValue(Boolean.TRUE);
        } else {
            this.LJFF.postValue(Boolean.FALSE);
        }
    }

    public final EventMapBuilder LIZIZ() throws JSONException, NumberFormatException {
        String uid;
        String str;
        Long lLIZ;
        String second;
        String curUserId;
        String str2;
        String uid2;
        Pair<Integer, String> livePushOpenType;
        Long lLIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.LJIIIZ);
        User user = this.LJIIJJI;
        String uid3 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", uid);
        C11AB c11ab = this.LJ;
        long j = 0;
        if (c11ab != null && (lLIZIZ = c11ab.LIZIZ()) != null && lLIZIZ.longValue() == 0) {
            str = "single";
        } else {
            str = "multiple";
        }
        eventMapBuilderNewBuilder.appendParam("announce_type", str);
        C11AB c11ab2 = this.LJ;
        if (c11ab2 != null) {
            lLIZ = c11ab2.LIZ();
        } else {
            lLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("appointment_id", lLIZ);
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL == null || (livePushOpenType = iLiveOuterServiceLLLLLLIL.getLivePushOpenType()) == null || (second = livePushOpenType.getSecond()) == null) {
            second = "";
        }
        eventMapBuilderNewBuilder.appendParam("push_open_type", second);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = null;
        }
        User user2 = this.LJIIJJI;
        if (user2 != null) {
            uid3 = user2.getUid();
        }
        if (TextUtils.equals(curUserId, String.valueOf(uid3))) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_anchor", str2);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            User user3 = this.LJIIJJI;
            if (user3 != null && (uid2 = user3.getUid()) != null) {
                j = Long.parseLong(uid2);
            }
            jSONObject.put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2.put("event_author_id", j)));
            eventMapBuilderNewBuilder.appendParam("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            return eventMapBuilderNewBuilder;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.liv748", "gebui", "java/lang/Exception", ProfileManager.VERSION);
            return eventMapBuilderNewBuilder;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.profile.model.User r18) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.LiveDynamicViewModel.LJ(com.ss.android.ugc.aweme.profile.model.User):void");
    }
}
