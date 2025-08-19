package com.ss.android.ugc.aweme.im.abtest;

import X.C1395310mIw;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.QueueConfig;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.QueueType;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("im_queue_config_key")
/* loaded from: classes40.dex */
public final class IMQueueConfigExp {
    public static final QueueConfig LIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final C1395310mIw LIZIZ;
    public static final Lazy LIZJ;

    static {
        QueueConfig queueConfig = new QueueConfig(QueueType.QUEUE_DEFAULT, 1, 60);
        LIZ = queueConfig;
        C1395310mIw c1395310mIw = new C1395310mIw(null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new QueueConfig(QueueType.QUEUE_ALL_SCENE, 1, 60));
        arrayList.add(queueConfig);
        c1395310mIw.LIZIZ(arrayList);
        LIZIZ = c1395310mIw;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(660));
    }
}
