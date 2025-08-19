package com.bytedance.android.xr.ringtone.ui.viewmodel;

import X.C1305404wz;
import X.C14IP;
import X.C1740710vI2;
import X.C1791930wce;
import X.C1818860xK5;
import X.C1DQ2;
import X.C370510EXu;
import X.C533620KpZ;
import android.content.Context;
import android.webkit.CookieManager;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.xr.ringtone.XrRingToneManager;
import com.bytedance.android.xr.ringtone.ui.select.XrRingTonePageType;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.model.JumpRingToneParams;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes31.dex */
public final class XrRingToneMediatorViewModel extends ViewModel {
    public static final /* synthetic */ int k = 0;
    public JumpRingToneParams b;
    public final MutableLiveData<XrRingTonePageType> d;
    public final MutableLiveData e;
    public final MediatorLiveData<Music> f;
    public final MutableLiveData<Music> g;
    public final MutableLiveData h;
    public final MutableLiveData<C533620KpZ> i;
    public final MutableLiveData j;
    public final C1791930wce a = new C1791930wce(CoroutineExceptionHandler.Key);
    public final C1DQ2 c = MusicServiceV2Impl.LIZJ().LJIIIIZZ(null);

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c.release();
    }

    public final void pause() {
        this.c.LJFF();
        this.c.LIZIZ();
    }

    public XrRingToneMediatorViewModel() {
        MutableLiveData<XrRingTonePageType> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = mutableLiveData;
        MediatorLiveData<Music> mediatorLiveData = new MediatorLiveData<>();
        this.f = mediatorLiveData;
        XrRingToneManager.LIZ.getClass();
        mediatorLiveData.addSource(XrRingToneManager.LIZLLL, new C1305404wz(new ALambdaS896S0100000_12(this, 58)));
        MutableLiveData<Music> mutableLiveData2 = new MutableLiveData<>();
        this.g = mutableLiveData2;
        this.h = mutableLiveData2;
        MutableLiveData<C533620KpZ> mutableLiveData3 = new MutableLiveData<>();
        this.i = mutableLiveData3;
        this.j = mutableLiveData3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void al1() {
        Music music;
        String str;
        if (C1818860xK5.LIZJ.LIZ.isInAvCall() || (music = (Music) this.h.getValue()) == null) {
            return;
        }
        C14IP c14ip = new C14IP();
        c14ip.LJII = String.valueOf(music.getId());
        c14ip.LJFF = music.getDuration();
        UrlModel playUrl = music.getPlayUrl();
        List<String> urlList = null;
        if (playUrl != null) {
            urlList = playUrl.getUrlList();
        }
        c14ip.LIZIZ = urlList;
        if (music.isNeedSetCookie()) {
            List<String> list = c14ip.LIZIZ;
            if (list == null || (str = list.get(0)) == null) {
                str = "";
            }
            String cookie = CookieManager.getInstance().getCookie(str);
            HashMap<String, String> map = new HashMap<>();
            map.put("cookie", cookie);
            c14ip.LJI = map;
        }
        this.c.LJI(c14ip, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void dl1(Music music) {
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(music, "music");
        long id = music.getId();
        Music music2 = (Music) this.h.getValue();
        if (music2 != null) {
            numberValueOf = Long.valueOf(music2.getId());
        } else {
            numberValueOf = -1;
        }
        if ((numberValueOf instanceof Long) && id == numberValueOf.longValue()) {
            this.g.setValue(null);
            pause();
        }
    }

    public final void bl1(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().plus(this.a), null, new XrRingToneMediatorViewModel$resetToDefaultMusic$1(z, context, new C370510EXu(0, null), null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void cl1(Music music, boolean z) {
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(music, "music");
        long id = music.getId();
        Music music2 = (Music) this.h.getValue();
        if (music2 != null) {
            numberValueOf = Long.valueOf(music2.getId());
        } else {
            numberValueOf = -1;
        }
        if ((numberValueOf instanceof Long) && id == numberValueOf.longValue()) {
            return;
        }
        this.g.setValue(music);
        if (z) {
            al1();
        }
    }

    public static void Zk1(JumpRingToneParams jumpRingToneParams, boolean z) {
        String str;
        if (jumpRingToneParams == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String enterFrom = jumpRingToneParams.getEnterFrom();
        String str2 = "";
        if (enterFrom == null) {
            enterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        String enterMethod = jumpRingToneParams.getEnterMethod();
        if (enterMethod == null) {
            enterMethod = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        String toUserId = jumpRingToneParams.getToUserId();
        if (toUserId != null) {
            str2 = toUserId;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
        if (z) {
            str = "success";
        } else {
            str = "failure";
        }
        eventMapBuilderNewBuilder.appendParam("set_status", str);
        String ringtoneSetPanelEnterMethod = jumpRingToneParams.getRingtoneSetPanelEnterMethod();
        String ringtoneSetPanelEnterFrom = jumpRingToneParams.getRingtoneSetPanelEnterFrom();
        if (IMExtensionsKt.isNonNullOrEmpty(ringtoneSetPanelEnterFrom)) {
            eventMapBuilderNewBuilder.appendParam("ringtone_set_panel_enter_from", ringtoneSetPanelEnterFrom);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(ringtoneSetPanelEnterMethod)) {
            eventMapBuilderNewBuilder.appendParam("ringtone_set_panel_enter_method", ringtoneSetPanelEnterMethod);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("call_ringtone_set_result", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel", "com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel", "logUseMusicResult", "(Lcom/ss/android/ugc/aweme/im/service/model/JumpRingToneParams;Z)V", "0");
    }

    public final void Yk1(Context context, Music music, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            UIUtils.displayToast(context, R.string.__res_0x7f11bb2d);
            return;
        }
        this.i.setValue(new C533620KpZ(music, z));
        if (z) {
            i = R.string.__res_0x7f11bb21;
        } else {
            i = R.string.__res_0x7f11bb20;
        }
        UIUtils.displayToast(context, i);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().plus(this.a), null, new XrRingToneMediatorViewModel$collectMusic$1(music, z, null), 2, null);
    }

    public final void el1(Context context, Music music, JumpRingToneParams jumpRingToneParams, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().plus(this.a), null, new XrRingToneMediatorViewModel$useMusic$1(music, context, i, this, jumpRingToneParams, new C370510EXu(1, String.valueOf(music.getId())), null), 2, null);
    }
}
