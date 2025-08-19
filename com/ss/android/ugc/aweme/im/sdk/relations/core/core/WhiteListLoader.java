package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import X.C0FF8;
import X.C1748690vUu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS477S0200000_4;

/* loaded from: classes6.dex */
public final class WhiteListLoader extends Loader<IMUser, IMContact> {
    public final Map<String, String> LJIIIIZZ;
    public Function0<? extends List<String>> LJIIIZ;

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<IMUser> LJII() {
        throw new UnsupportedOperationException("WhiteListLoader not support load more");
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final Function1<IMUser, IMContact> LJ() {
        return AFLambdaS367S0000000_13.get$arr$(164);
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<IMUser> LJI() throws InterruptedException {
        List<String> listEmptyList;
        Object value;
        if (this.LJIIIIZZ == null) {
            return new ArrayList();
        }
        Function0<? extends List<String>> function0 = this.LJIIIZ;
        if (function0 == null || (listEmptyList = function0.invoke()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Map<String, String> map = this.LJIIIIZZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, String> next = it.next();
            if (!listEmptyList.contains(next.getKey()) && C1748690vUu.LIZ(next.getValue())) {
                z = true;
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = (String) entry.getKey();
            c0ff8.LIZ.LIZIZ = (String) entry.getValue();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "WhiteListLoader-loadInternal";
            IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
            if (iMUserLJJIFFI == null && (value = entry.getValue()) != null) {
                arrayList.add(value);
            }
            if (iMUserLJJIFFI != null) {
                arrayList2.add(iMUserLJJIFFI);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (!arrayList.isEmpty()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            C0FF8 c0ff82 = new C0FF8();
            c0ff82.LIZ.LIZLLL = CollectionsKt___CollectionsKt.take(arrayList, 50);
            c0ff82.LIZ.LJ = "WhiteListLoader-loadInternal";
            c0ff82.LIZIZ(UserRequestParam.Scene.NET);
            IMUserRepository.LJIILLIIL(c0ff82.LIZ, new ALambdaS477S0200000_4((List) arrayList3, (List<IMUser>) countDownLatch, (CountDownLatch) 44));
            try {
                countDownLatch.await(3L, TimeUnit.SECONDS);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.co.co.whi3", "loint1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        arrayList3.addAll(0, arrayList2);
        return arrayList3;
    }

    public WhiteListLoader(Map<String, String> map) {
        this.LJIIIIZZ = map;
    }
}
