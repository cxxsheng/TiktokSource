package com.ss.android.ugc.aweme.enterprise.shop;

import X.C1329350kaY;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.enterprise.shop.model.BackgroundInfo;
import com.ss.android.ugc.aweme.enterprise.shop.model.ImageInfo;
import com.ss.android.ugc.aweme.enterprise.shop.model.ShopBackgroundInfo;
import com.ss.android.ugc.aweme.enterprise.shop.model.VideoInfo;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopViewModel$requestShopBackground$1", f = "EnterpriseShopViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EnterpriseShopViewModel$requestShopBackground$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $secUid;
    public int label;
    public final /* synthetic */ EnterpriseShopViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseShopViewModel$requestShopBackground$1(EnterpriseShopViewModel enterpriseShopViewModel, String str, Continuation<? super EnterpriseShopViewModel$requestShopBackground$1> continuation) {
        super(2, continuation);
        this.this$0 = enterpriseShopViewModel;
        this.$secUid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterpriseShopViewModel$requestShopBackground$1(this.this$0, this.$secUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ShopBackgroundInfo shopBackgroundInfo;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ImageInfo image = null;
        VideoInfo video = null;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                EnterpriseShopViewModel$requestShopBackground$1$backgroundInfo$1 enterpriseShopViewModel$requestShopBackground$1$backgroundInfo$1 = new EnterpriseShopViewModel$requestShopBackground$1$backgroundInfo$1(this.this$0, this.$secUid, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, enterpriseShopViewModel$requestShopBackground$1$backgroundInfo$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            shopBackgroundInfo = (ShopBackgroundInfo) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.sho1.EnterpriseShopViewModel$requestShopBackground$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            String str = this.this$0.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestShopBackground error, ");
            sb.append(e.getMessage());
            ALog.e(str, StringBuilderCache.release(sb));
            shopBackgroundInfo = null;
        }
        if (shopBackgroundInfo != null) {
            EnterpriseShopViewModel enterpriseShopViewModel = this.this$0;
            int i2 = C1329350kaY.LIZIZ;
            C1329350kaY.LJI = shopBackgroundInfo.getEventParams();
            ArrayList<BackgroundInfo> backgroundList = shopBackgroundInfo.getBackgroundList();
            if (backgroundList != null && backgroundList.size() > 0) {
                if (shopBackgroundInfo.getBackgroundType() == 2) {
                    MutableLiveData<VideoInfo> mutableLiveData = enterpriseShopViewModel.b;
                    BackgroundInfo backgroundInfo = backgroundList.get(0);
                    if (backgroundInfo != null) {
                        video = backgroundInfo.getVideo();
                    }
                    mutableLiveData.setValue(video);
                } else {
                    BackgroundInfo backgroundInfo2 = backgroundList.get(0);
                    if (backgroundInfo2 != null) {
                        image = backgroundInfo2.getImage();
                    }
                    if (image != null) {
                        image.setSource(shopBackgroundInfo.getSource());
                    }
                    enterpriseShopViewModel.c.setValue(image);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
