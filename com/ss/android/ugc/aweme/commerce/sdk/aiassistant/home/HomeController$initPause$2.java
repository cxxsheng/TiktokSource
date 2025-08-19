package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home;

import X.C550160Lb9;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home.HomeController$initPause$2", f = "HomeController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class HomeController$initPause$2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ HomeController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeController$initPause$2(HomeController homeController, Continuation<? super HomeController$initPause$2> continuation) {
        super(2, continuation);
        this.this$0 = homeController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HomeController$initPause$2 homeController$initPause$2 = new HomeController$initPause$2(this.this$0, continuation);
        homeController$initPause$2.L$0 = obj;
        return homeController$initPause$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strRelease;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            ECSmartImageView eCSmartImageView = this.this$0.LJIILIIL;
            if (eCSmartImageView == null) {
                return Unit.INSTANCE;
            }
            if (str == null || (strRelease = C550160Lb9.LIZ(str)) == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("res://");
                sb.append(eCSmartImageView.getContext().getPackageName());
                sb.append('/');
                sb.append(R.drawable.__res_0x7f08120a);
                strRelease = StringBuilderCache.release(sb);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strRelease);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.into(eCSmartImageView);
            lightenImageRequestBuilderLoad.display();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
