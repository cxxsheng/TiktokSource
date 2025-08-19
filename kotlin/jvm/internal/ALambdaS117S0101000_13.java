package kotlin.jvm.internal;

import X.C0LSA;
import X.C0LSB;
import X.C563400LwV;
import X.C563480Lwd;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.accessibilityLib_Core.engine.AccessibilityConfigEngine;
import com.bytedance.android.accessibilityLib_Core.processor.RemoteConfigProcessor;
import com.bytedance.android.accessibilityLib_Core.processor.ViewTraverseProcessor;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.repo.DefaultMediaCursorProviderObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.detailfeed.model.AwemeV1AwemeDeleteResponse;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public class ALambdaS117S0101000_13 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS117S0101000_13 aLambdaS117S0101000_13, Object obj) {
        AppWidgetManager.getInstance((Context) aLambdaS117S0101000_13.l0).notifyAppWidgetViewDataChanged(aLambdaS117S0101000_13.i1, R.id.syt);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS117S0101000_13 aLambdaS117S0101000_13, Object obj) {
        List updateData = (List) obj;
        Intrinsics.checkNotNullParameter(updateData, "$this$updateData");
        updateData.addAll(aLambdaS117S0101000_13.i1, (List) aLambdaS117S0101000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS117S0101000_13 aLambdaS117S0101000_13, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WeakHashMap weakHashMap = (WeakHashMap) aLambdaS117S0101000_13.l0;
        if (AccessibilityConfigEngine.LIZJ && it.isAttachedToWindow() && !RemoteConfigProcessor.LJ) {
            z = true;
        } else {
            z = false;
        }
        weakHashMap.put(it, Boolean.valueOf(z));
        C563400LwV c563400LwV = (C563400LwV) ViewTraverseProcessor.LIZIZ.getValue();
        int iLIZ = aLambdaS117S0101000_13.i1;
        if (iLIZ == 0 || iLIZ == -1) {
            iLIZ = C563480Lwd.LIZ(it);
        }
        c563400LwV.LIZ(iLIZ, it, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS117S0101000_13 aLambdaS117S0101000_13, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cost", System.currentTimeMillis() - DefaultMediaCursorProviderObserver.LIZIZ);
        MediaType mediaType = (MediaType) aLambdaS117S0101000_13.l0;
        Intrinsics.checkNotNullParameter(mediaType, "<this>");
        if (mediaType == MediaType.VIDEO) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "image";
        }
        creativeMobEvent.appendParam("mediaType", str);
        creativeMobEvent.appendParam("cursorCount", aLambdaS117S0101000_13.i1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS117S0101000_13 aLambdaS117S0101000_13, Object obj) {
        EventMapBuilder mobTeenPersonalWorkDetailActionResult = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(mobTeenPersonalWorkDetailActionResult, "$this$mobTeenPersonalWorkDetailActionResult");
        AwemeV1AwemeDeleteResponse awemeV1AwemeDeleteResponse = (AwemeV1AwemeDeleteResponse) ((C0LSA) aLambdaS117S0101000_13.l0).b;
        String str = null;
        if (awemeV1AwemeDeleteResponse != null) {
            str = (String) new C0LSB(awemeV1AwemeDeleteResponse, "aid", null).LIZ();
        }
        mobTeenPersonalWorkDetailActionResult.appendParam("group_id", str);
        mobTeenPersonalWorkDetailActionResult.appendParam("is_success", aLambdaS117S0101000_13.i1);
        mobTeenPersonalWorkDetailActionResult.appendParam("action", "delete");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS117S0101000_13 aLambdaS117S0101000_13, Object obj) {
        Integer numValueOf;
        EventMapBuilder onEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(onEvent, "$this$onEvent");
        onEvent.appendParam("private_type", 1);
        onEvent.appendParam("is_success", aLambdaS117S0101000_13.i1);
        ApiServerException apiServerException = (ApiServerException) aLambdaS117S0101000_13.l0;
        String errorMsg = null;
        if (apiServerException != null) {
            numValueOf = Integer.valueOf(apiServerException.getErrorCode());
        } else {
            numValueOf = null;
        }
        onEvent.appendParam("error_code", numValueOf);
        ApiServerException apiServerException2 = (ApiServerException) aLambdaS117S0101000_13.l0;
        if (apiServerException2 != null) {
            errorMsg = apiServerException2.getErrorMsg();
        }
        onEvent.appendParam("error_desc", errorMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS117S0101000_13 aLambdaS117S0101000_13, Object obj) {
        String string;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Bundle extras = ((Intent) aLambdaS117S0101000_13.l0).getExtras();
        if (extras != null) {
            string = extras.getString("key_calling_context");
        } else {
            string = null;
        }
        creativeMobEvent.appendParam("key_transaction_id", aLambdaS117S0101000_13.i1);
        creativeMobEvent.appendParam("key_calling_context", string);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS117S0101000_13 aLambdaS117S0101000_13, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.width = (aLambdaS117S0101000_13.i1 * 2) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((DuxAvatar.AvatarSize) aLambdaS117S0101000_13.l0).getDpValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        updateLayoutParams.height = (aLambdaS117S0101000_13.i1 * 2) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((DuxAvatar.AvatarSize) aLambdaS117S0101000_13.l0).getDpValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S0101000_13(int i, ApiServerException apiServerException, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = apiServerException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S0101000_13(int i, DuxAvatar.AvatarSize avatarSize, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = avatarSize;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS117S0101000_13(int i, int i2, List<Aweme> list) {
        super(1);
        this.$t = list;
        this.i1 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S0101000_13(Intent intent, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = intent;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS117S0101000_13(WeakHashMap weakHashMap, WeakHashMap<View, Boolean> weakHashMap2, int i) {
        super(1);
        this.$t = i;
        this.l0 = weakHashMap;
        this.i1 = weakHashMap2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S0101000_13(Context context, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = context;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS117S0101000_13(C0LSA c0lsa, C0LSA<AwemeV1AwemeDeleteResponse> c0lsa2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0lsa;
        this.i1 = c0lsa2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S0101000_13(MediaType mediaType, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = mediaType;
        this.i1 = i;
    }
}
