package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel;

import X.C0FQE;
import X.C1008460cEz;
import X.C1750380vXd;
import X.C1836580xmf;
import X.C1836630xmk;
import X.C1849320y7D;
import X.C1866710yZG;
import Y.ACallableS14S1000000_34;
import Y.AConsumerS123S0100000_36;
import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMonitorHelper;
import com.ss.android.ugc.aweme.im.sdk.monitor.MonitorData;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApi;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class OtherPublicGroupViewModel extends BaseGroupViewModel implements WeakHandler.IHandler {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f10722J = 0;
    public Disposable A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public int G;
    public Map<String, String> H;
    public boolean I;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 515));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(595));
    public final MutableLiveData<Boolean> r;
    public final MutableLiveData<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<List<OtherPublicGroup>> f10723t;
    public final List<OtherPublicGroup> u;
    public List<Long> v;
    public final MutableLiveData<Boolean> w;
    public int x;
    public boolean y;
    public float z;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.BaseGroupViewModel, X.InterfaceC1836820xn3
    public final void af0() {
        List<OtherPublicGroup> value = this.f10723t.getValue();
        if (value != null) {
            this.f10723t.postValue(value);
        }
    }

    public final MutableLiveData<Boolean> cl1() {
        return (MutableLiveData) this.E.getValue();
    }

    public OtherPublicGroupViewModel() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.r = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.s = mutableLiveData2;
        this.f10723t = new MutableLiveData<>();
        this.u = new ArrayList();
        this.w = new MutableLiveData<>();
        this.z = 1.0f;
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(271));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(270));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(269));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(597));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(596));
        mutableLiveData2.setValue(Boolean.FALSE);
        mutableLiveData.setValue(Boolean.TRUE);
        this.I = true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.BaseGroupViewModel
    public final void Yk1(String userSecId) {
        Intrinsics.checkNotNullParameter(userSecId, "userSecId");
        IMLog.i("OtherFansGroupViewModel", "fetch other fansGroup ");
        this.e = userSecId;
        this.f = System.currentTimeMillis();
        MonitorData monitorDataLIZ = ImMonitorHelper.LIZ("im_other_fans_group_activity");
        if (monitorDataLIZ != null) {
            MonitorData.traceTag$default(monitorDataLIZ, "request_start", null, 2, null);
        }
        Handler handler = (Handler) this.p.getValue();
        ImApi imApi = C1750380vXd.LIZ;
        C1008460cEz.LIZIZ().LIZ(handler, new ACallableS14S1000000_34(userSecId, 2), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r25) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.OtherPublicGroupViewModel.handleMsg(android.os.Message):void");
    }

    public final void bl1(Function1 callback, Long l) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (l == null) {
            callback.invoke(Boolean.FALSE);
        } else {
            this.A = C1836630xmk.LIZ.fetchLiveSubscribeInfo(ImApiDyeHelper.LIZ(false), l.longValue()).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(callback, (Function1<? super Boolean, Unit>) 252), 49), new AConsumerS123S0100000_36((Function1) new ALambdaS886S0100000_2(callback, (Function1<? super Bitmap, Unit>) 262), 49));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.BaseGroupViewModel
    public final void al1(String enterMethod, OtherPublicGroup fansGroup, int i) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(fansGroup, "fansGroup");
        String strLJFF = fansGroup.LJFF();
        if (fansGroup instanceof C1836580xmf) {
            String strLIZ = C0FQE.LIZ();
            strLIZ.toString();
            String strValueOf = String.valueOf(fansGroup.LJIIIIZZ());
            String strValueOf2 = String.valueOf(fansGroup.LJIIIZ());
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("user_id", strLIZ);
            c1849320y7D.LJJIFFI("group_id", strValueOf);
            c1849320y7D.LJJIFFI("author_id", strValueOf2);
            c1849320y7D.LJJIFFI("event_type", "direct");
            C1866710yZG.LJFF("recommend_fans_group_card_click", c1849320y7D.builder());
            str = "recommend_fans_card";
            strLJFF = "";
        } else {
            str = "others_group_list";
        }
        String strValueOf3 = String.valueOf(fansGroup.LJIIIIZZ());
        int i2 = this.c;
        String str3 = this.d;
        Integer numLJIILIIL = fansGroup.LJIILIIL();
        if (numLJIILIIL != null && numLJIILIIL.intValue() == 1) {
            str2 = "join";
        } else {
            str2 = "apply";
        }
        String str4 = this.g;
        String strLJIILL = fansGroup.LJIILL();
        HashMap map = new HashMap();
        map.put("to_conversation_id", strValueOf3);
        map.put("enter_from", str);
        map.put("enter_method", enterMethod);
        if (i2 >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append("");
            map.put("follow_status", StringBuilderCache.release(sb));
        }
        map.put("author_id", str3);
        map.put("button_type", str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append("");
        map.put("status", StringBuilderCache.release(sb2));
        if (str.equals("others_fan_group_list")) {
            map.put("previous_page", str4);
        }
        if (!TextUtils.isEmpty("fans")) {
            map.put("group_type", "fans");
        }
        if (strLJIILL != null) {
            map.put("tag", strLJIILL);
        }
        if (strLJFF != null) {
            map.put("group_create_type", strLJFF);
        }
        C1866710yZG.LJFF("im_apply_for_group", map);
    }
}
