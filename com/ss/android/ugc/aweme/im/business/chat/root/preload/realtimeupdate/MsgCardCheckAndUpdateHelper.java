package com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate;

import X.C1714760ucB;
import X.C1733150v5q;
import X.C1733160v5r;
import X.InterfaceC1714930ucS;
import X.RunnableC1714790ucE;
import Y.ACallableS127S0200000_34;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.MsgCardCheckAndUpdateHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.handler.AwemeCoverCheckAndUpdateHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.handler.ICheckHandlerService;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.realtimeupdate.handler.CheckHandlerServiceImpl;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

/* loaded from: classes29.dex */
public final class MsgCardCheckAndUpdateHelper {
    public final C1714760ucB LIZ = new C1714760ucB(this);
    public final MutableLiveData<Message> LIZIZ = new MutableLiveData<>();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(409));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(220));
    public final List<Message> LJ = new ArrayList();
    public final RunnableC1714790ucE LJFF = new Runnable() { // from class: X.0ucE
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (((ArrayList) this.a.LJ).isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            MsgCardCheckAndUpdateHelper msgCardCheckAndUpdateHelper = this.a;
            arrayList.addAll(msgCardCheckAndUpdateHelper.LJ);
            ((ArrayList) msgCardCheckAndUpdateHelper.LJ).clear();
            MsgCardCheckAndUpdateHelper msgCardCheckAndUpdateHelper2 = this.a;
            msgCardCheckAndUpdateHelper2.getClass();
            ImTask.callInBackground("MsgCardCheckAndUpdateHelper_handleMessageQueryAsync", new ACallableS127S0200000_34(msgCardCheckAndUpdateHelper2, arrayList, 0));
        }
    };
    public final List<InterfaceC1714930ucS> LJI;

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0ucE] */
    public MsgCardCheckAndUpdateHelper() {
        ICheckHandlerService iCheckHandlerServiceLIZIZ;
        List<C1733160v5r> listLIZ;
        ArrayList arrayList = new ArrayList();
        this.LJI = arrayList;
        arrayList.add(new AwemeCoverCheckAndUpdateHandler(this));
        arrayList.add(new C1733150v5q(this));
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICheckHandlerService.class, false);
        if (serviceFromMap != null) {
            iCheckHandlerServiceLIZIZ = (ICheckHandlerService) serviceFromMap;
        } else {
            iCheckHandlerServiceLIZIZ = CheckHandlerServiceImpl.LIZIZ();
        }
        if (iCheckHandlerServiceLIZIZ != null && (listLIZ = iCheckHandlerServiceLIZIZ.LIZ(this)) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                ((ArrayList) this.LJI).add(it.next());
            }
        }
    }
}
