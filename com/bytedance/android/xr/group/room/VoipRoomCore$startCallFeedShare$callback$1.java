package com.bytedance.android.xr.group.room;

import X.AbstractC1816710xGc;
import X.C1816720xGd;
import X.C1817750xII;
import X.C1820260xML;
import X.C1824690xTU;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.event.XrBizType;
import com.bytedance.android.xr.group.VoipStartFailedReason;
import com.bytedance.android.xr.utils.SafeNotifyHelper;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class VoipRoomCore$startCallFeedShare$callback$1 extends AbstractC1816710xGc<ResultData<VoipInfoV2>> {
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ XrBizType LJFF;
    public final /* synthetic */ Object LJI;
    public final /* synthetic */ Ref.BooleanRef LJII;
    public final /* synthetic */ String[] LJIIIIZZ;
    public final /* synthetic */ Long LJIIIZ;
    public final /* synthetic */ List<Pair<Long, String>> LJIIJ;
    public final /* synthetic */ VoipRoomCore LJIIJJI;
    public final /* synthetic */ long LJIIL;
    public final /* synthetic */ Function1<Boolean, Unit> LJIILIIL;
    public final /* synthetic */ String LJIILJJIL;
    public final /* synthetic */ Integer[] LJIILL;

    @Override // X.AbstractC1816710xGc
    public final C1816720xGd LIZ() {
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        return new C1816720xGd("put", null, this.LJIIL, "caller", UGCMonitor.TYPE_VIDEO, "group", "caller", null, 130);
    }

    @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
    public final void onSuccess(Object obj, List list) throws JSONException {
        final ResultData resultData = (ResultData) obj;
        super.onSuccess(resultData, list);
        C1817750xII.LIZIZ("/im/voip/call/create/", XrMediaType.CO_PLAY_WATCH, this.LIZLLL, VoipStartFailedReason.SUCCESS);
        ConcurrentHashMap<String, C1820260xML> concurrentHashMap = AvCallFrequencyChecker.LIZ;
        String str = this.LJ;
        final XrBizType xrBizType = this.LJFF;
        final Object obj2 = this.LJI;
        final Ref.BooleanRef booleanRef = this.LJII;
        final String[] strArr = this.LJIIIIZZ;
        final Long l = this.LJIIIZ;
        final List<Pair<Long, String>> list2 = this.LJIIJ;
        final String str2 = this.LIZLLL;
        final VoipRoomCore voipRoomCore = this.LJIIJJI;
        final long j = this.LJIIL;
        final int i = 1;
        final Function1<Boolean, Unit> function1 = this.LJIILIIL;
        AvCallFrequencyChecker.LIZIZ(str, new Function1<Boolean, Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$startCallFeedShare$callback$1$onSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:103:0x020a  */
            /* JADX WARN: Removed duplicated region for block: B:105:0x021e  */
            /* JADX WARN: Removed duplicated region for block: B:109:0x0233  */
            /* JADX WARN: Removed duplicated region for block: B:133:0x02a8  */
            /* JADX WARN: Removed duplicated region for block: B:137:0x02b4  */
            /* JADX WARN: Removed duplicated region for block: B:138:0x02ba  */
            /* JADX WARN: Removed duplicated region for block: B:139:0x02be  */
            /* JADX WARN: Removed duplicated region for block: B:141:0x02c2  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x02c5  */
            /* JADX WARN: Removed duplicated region for block: B:143:0x02c8  */
            /* JADX WARN: Removed duplicated region for block: B:146:0x02cf  */
            /* JADX WARN: Removed duplicated region for block: B:183:0x0341 A[PHI: r23
              0x0341: PHI (r23v6 java.lang.String) = (r23v0 java.lang.String), (r23v7 java.lang.String) binds: [B:182:0x033f, B:180:0x033b] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:187:0x034b A[PHI: r23
              0x034b: PHI (r23v1 java.lang.String) = (r23v0 java.lang.String), (r23v6 java.lang.String), (r23v6 java.lang.String) binds: [B:182:0x033f, B:184:0x0343, B:186:0x0349] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:189:0x034f A[PHI: r23 r25
              0x034f: PHI (r23v5 java.lang.String) = (r23v1 java.lang.String), (r23v6 java.lang.String) binds: [B:188:0x034d, B:186:0x0349] A[DONT_GENERATE, DONT_INLINE]
              0x034f: PHI (r25v4 java.lang.String) = (r25v0 java.lang.String), (r25v5 java.lang.String) binds: [B:188:0x034d, B:186:0x0349] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:221:0x03e7 A[PHI: r23 r25
              0x03e7: PHI (r23v2 java.lang.String) = (r23v1 java.lang.String), (r23v5 java.lang.String), (r23v5 java.lang.String), (r23v5 java.lang.String) binds: [B:188:0x034d, B:190:0x0351, B:192:0x0357, B:194:0x035f] A[DONT_GENERATE, DONT_INLINE]
              0x03e7: PHI (r25v1 java.lang.String) = (r25v0 java.lang.String), (r25v4 java.lang.String), (r25v4 java.lang.String), (r25v4 java.lang.String) binds: [B:188:0x034d, B:190:0x0351, B:192:0x0357, B:194:0x035f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:245:0x046f  */
            /* JADX WARN: Removed duplicated region for block: B:249:0x0482  */
            /* JADX WARN: Removed duplicated region for block: B:268:0x04c3  */
            /* JADX WARN: Removed duplicated region for block: B:321:0x059a  */
            /* JADX WARN: Removed duplicated region for block: B:328:0x05ce  */
            /* JADX WARN: Removed duplicated region for block: B:331:0x05d4 A[PHI: r40
              0x05d4: PHI (r40v2 java.lang.String) = (r40v1 java.lang.String), (r40v4 java.lang.String) binds: [B:329:0x05d0, B:265:0x04b4] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:332:0x05d8  */
            /* JADX WARN: Removed duplicated region for block: B:333:0x05db  */
            /* JADX WARN: Removed duplicated region for block: B:334:0x05df  */
            /* JADX WARN: Removed duplicated region for block: B:339:0x05f6  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00ca  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00f4  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0102  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0110  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x011e  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x014d  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x015b  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x0169  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x0177  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0185  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x01b6  */
            /* JADX WARN: Removed duplicated region for block: B:86:0x01c5  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x01f4  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean r48) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1533
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.VoipRoomCore$startCallFeedShare$callback$1$onSuccess$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, true);
    }

    @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
    public final void onError(final C1824690xTU errorData, final List<? extends XQNameValuePair> list) throws JSONException {
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        ConcurrentHashMap<String, C1820260xML> concurrentHashMap = AvCallFrequencyChecker.LIZ;
        AvCallFrequencyChecker.LIZIZ(this.LJ, AFLambdaS394S0000000_36.get$arr$(30), false);
        this.LJIIJJI.LIZJ(true);
        int i = errorData.LIZ;
        if (i == 10002) {
            final VoipRoomCore voipRoomCore = this.LJIIJJI;
            final Long l = this.LJIIIZ;
            final List<Pair<Long, String>> list2 = this.LJIIJ;
            final Object obj = this.LJI;
            final String str = this.LJIILJJIL;
            final Function1<Boolean, Unit> function1 = this.LJIILIIL;
            Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$startCallFeedShare$callback$1$onError$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws JSONException {
                    if (bool.booleanValue()) {
                        voipRoomCore.LJIL(l, list2, obj, str, function1, new Integer[0]);
                    } else {
                        super/*X.0xGc*/.onError(errorData, list);
                    }
                    return Unit.INSTANCE;
                }
            };
            voipRoomCore.getClass();
            VoipRoomCore.LJIIJ(errorData, function12);
        } else if (i == 9986) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb05, ToastType.TYPE_SHOW_GLOBAL, null, 9);
        } else if (((List) SafeNotifyHelper.LIZ.getValue()).contains(Integer.valueOf(i))) {
            int i2 = errorData.LIZ;
            String str2 = this.LIZLLL;
            List<Pair<Long, String>> list3 = this.LJIIJ;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                Object first = ((Pair) it.next()).getFirst();
                if (first != null) {
                    arrayList.add(first);
                }
            }
            final VoipRoomCore voipRoomCore2 = this.LJIIJJI;
            final Long l2 = this.LJIIIZ;
            final List<Pair<Long, String>> list4 = this.LJIIJ;
            final Object obj2 = this.LJI;
            final String str3 = this.LJIILJJIL;
            final Function1<Boolean, Unit> function13 = this.LJIILIIL;
            final Integer[] numArr = this.LJIILL;
            SafeNotifyHelper.LJFF(i2, str2, "co_play_watch", arrayList, new Function0<Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$startCallFeedShare$callback$1$onError$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    voipRoomCore2.LJIL(l2, list4, obj2, str3, function13, (Integer[]) ArraysKt___ArraysJvmKt.plus((Object[]) numArr, (Object[]) new Integer[]{Integer.valueOf(errorData.LIZ)}));
                    return Unit.INSTANCE;
                }
            }, new ALambdaS310S0300000_36(this, (VoipRoomCore$startCallFeedShare$callback$1) errorData, (C1824690xTU) list, (List<? extends XQNameValuePair>) 16));
        } else {
            super.onError(errorData, list);
        }
        Function1<Boolean, Unit> function14 = this.LJIILIIL;
        if (function14 != null) {
            function14.invoke(Boolean.FALSE);
        }
        C1817750xII.LIZ("/im/voip/call/create/", XrMediaType.CO_PLAY_WATCH, this.LIZLLL, errorData.LIZ, errorData.LIZJ);
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        VoipRoomCore voipRoomCore3 = this.LJIIJJI;
        List<Pair<Long, String>> list5 = this.LJIIJ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        Iterator<T> it2 = list5.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((Number) ((Pair) it2.next()).getFirst()).longValue()));
        }
        voipRoomCore3.getClass();
        String strLJII = VoipRoomCore.LJII(arrayList2);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.LJIIL);
        XrRtcMonitorHelper xrRtcMonitorHelper2 = XrRtcMonitorHelper.LIZ;
        String strLJI = XrRtcMonitorHelper.LJI(Integer.valueOf(CallType.Call_TYPE_MULT.getValue()));
        XrRtcMonitorHelper.LJJIJIIJIL(this.LJFF, null, strLJII, Integer.valueOf(iCurrentTimeMillis), "0", String.valueOf(errorData.LIZ), strLJI, "new_audio", "caller", null, 2, 59402);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoipRoomCore$startCallFeedShare$callback$1(String str, String str2, XrBizType xrBizType, Object obj, Ref.BooleanRef booleanRef, String[] strArr, Long l, List list, VoipRoomCore voipRoomCore, long j, Function1 function1, String str3, Integer[] numArr) {
        super(true, false, 6);
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = xrBizType;
        this.LJI = obj;
        this.LJII = booleanRef;
        this.LJIIIIZZ = strArr;
        this.LJIIIZ = l;
        this.LJIIJ = list;
        this.LJIIJJI = voipRoomCore;
        this.LJIIL = j;
        this.LJIILIIL = function1;
        this.LJIILJJIL = str3;
        this.LJIILL = numArr;
    }
}
