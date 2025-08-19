package com.ss.android.ecom.pigeon.user.repo;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.jakewharton.disklrucache.DiskLruCache;
import com.ss.android.ecom.pigeon.base.cache.MemDiskCache;
import com.ss.android.ecom.pigeon.user.dto.ShopInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.user.repo.UserInfoRepository$writeShopInfoCacheBatch$1", f = "UserInfoRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class UserInfoRepository$writeShopInfoCacheBatch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Pair<String, ShopInfo>> $writeCacheList;
    public int label;
    public final /* synthetic */ UserInfoRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoRepository$writeShopInfoCacheBatch$1(List<Pair<String, ShopInfo>> list, UserInfoRepository userInfoRepository, Continuation<? super UserInfoRepository$writeShopInfoCacheBatch$1> continuation) {
        super(2, continuation);
        this.$writeCacheList = list;
        this.this$0 = userInfoRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserInfoRepository$writeShopInfoCacheBatch$1(this.$writeCacheList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        DiskLruCache.Editor editorEdit;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<Pair<String, ShopInfo>> list = this.$writeCacheList;
            UserInfoRepository userInfoRepository = this.this$0;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                MemDiskCache<ShopInfo> shopInfoCache = userInfoRepository.getShopInfoCache();
                String key = (String) pair.getFirst();
                Object second = pair.getSecond();
                shopInfoCache.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                shopInfoCache.LIZLLL();
                shopInfoCache.LIZIZ().put(key, second);
                try {
                    DiskLruCache diskLruCache = shopInfoCache.LJFF;
                    if (diskLruCache != null && (editorEdit = diskLruCache.edit(key)) != null) {
                        try {
                            editorEdit.set(0, shopInfoCache.LIZIZ.serialize(second));
                            editorEdit.set(1, String.valueOf(System.currentTimeMillis()));
                            editorEdit.commit();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.ba.ca.MemDiskCache", "se", "java/lang/Exception", ProfileManager.VERSION);
                            editorEdit.abortUnlessCommitted();
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.eco.pig.ba.ca.MemDiskCache", "se", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
