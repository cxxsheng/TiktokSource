package com.ss.android.ugc.aweme.feed.ui.colouring;

import android.graphics.Bitmap;
import android.graphics.Color;
import androidx.core.view.ViewCompat;
import androidx.palette.graphics.Palette;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.ColorUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.ab.FeedHorizontalColouringColorOptAB;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.colouring.HorizontalVideoLocalColouring$fillColor$3$1", f = "HorizontalVideoColouring.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class HorizontalVideoLocalColouring$fillColor$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ String $id;
    public final /* synthetic */ Bitmap $it;
    public int label;
    public final /* synthetic */ HorizontalVideoLocalColouring this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalVideoLocalColouring$fillColor$3$1(Bitmap bitmap, HorizontalVideoLocalColouring horizontalVideoLocalColouring, String str, Aweme aweme, Continuation<? super HorizontalVideoLocalColouring$fillColor$3$1> continuation) {
        super(2, continuation);
        this.$it = bitmap;
        this.this$0 = horizontalVideoLocalColouring;
        this.$id = str;
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HorizontalVideoLocalColouring$fillColor$3$1(this.$it, this.this$0, this.$id, this.$aweme, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Palette.Builder builderFrom = Palette.from(this.$it);
            builderFrom.LIZIZ();
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
            HorizontalVideoLocalColouring$fillColor$3$1$color$1 horizontalVideoLocalColouring$fillColor$3$1$color$1 = new HorizontalVideoLocalColouring$fillColor$3$1$color$1(builderFrom, this.$it, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, horizontalVideoLocalColouring$fillColor$3$1$color$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int iIntValue = ((Number) obj).intValue();
        if (this.this$0.LIZIZ()) {
            HorizontalVideoLocalColouring.g.put(this.$id, Boxing.boxInt(ViewCompat.MEASURED_STATE_MASK));
            return Unit.INSTANCE;
        }
        if (iIntValue == -16777216) {
            HorizontalVideoLocalColouring.g.put(this.$id, Boxing.boxInt(ViewCompat.MEASURED_STATE_MASK));
            return Unit.INSTANCE;
        }
        this.this$0.getClass();
        float[] fArr = new float[3];
        ColorUtils.RGBtoHSB(Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue), fArr);
        int iIntValue2 = ((Number) FeedHorizontalColouringColorOptAB.LIZ.getValue()).intValue();
        if (iIntValue2 != 1) {
            if (iIntValue2 == 2) {
                float f = fArr[0];
                if (f > 0.1f && f < 0.56f) {
                    if (fArr[1] > 0.24f) {
                        fArr[1] = 0.24f;
                    }
                    float f2 = fArr[2];
                    if (f2 < 0.16f) {
                        fArr[2] = 0.16f;
                    } else if (f2 > 0.26f) {
                        fArr[2] = 0.26f;
                    }
                } else {
                    if (fArr[1] > 0.4f) {
                        fArr[1] = 0.4f;
                    }
                    float f3 = fArr[2];
                    if (f3 < 0.16f) {
                        fArr[2] = 0.16f;
                    } else if (f3 > 0.36f) {
                        fArr[2] = 0.36f;
                    }
                }
                iIntValue = ColorUtils.HSBtoRGB(f, fArr[1], fArr[2]);
            }
        } else {
            if (fArr[1] > 0.36f) {
                fArr[1] = 0.36f;
            }
            float f4 = fArr[2];
            if (f4 < 0.16f) {
                fArr[2] = 0.16f;
            } else if (f4 > 0.4f) {
                fArr[2] = 0.4f;
            }
            iIntValue = ColorUtils.HSBtoRGB(fArr[0], fArr[1], fArr[2]);
        }
        this.this$0.LJ(iIntValue, this.$aweme);
        this.this$0.e.setVisibility(0);
        HorizontalVideoLocalColouring.g.put(this.$id, Boxing.boxInt(iIntValue));
        return Unit.INSTANCE;
    }
}
