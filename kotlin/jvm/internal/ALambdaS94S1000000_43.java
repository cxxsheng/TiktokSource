package kotlin.jvm.internal;

import X.C17SY;
import X.C18AL;
import X.C18AM;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class ALambdaS94S1000000_43 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1000000_43(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS94S1000000_43 aLambdaS94S1000000_43, Object obj) {
        C17SY it = (C17SY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String idString = it.LJI.getIdString();
        idString.toString();
        return Boolean.valueOf(Intrinsics.areEqual(idString, aLambdaS94S1000000_43.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS94S1000000_43 aLambdaS94S1000000_43, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete ");
        sb.append(aLambdaS94S1000000_43.s0);
        sb.append(" failed, reason ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("AnnounceCalendarUtil_tag", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS94S1000000_43 aLambdaS94S1000000_43, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete ");
        sb.append(aLambdaS94S1000000_43.s0);
        sb.append(" failed, reason ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("AudienceAnnounceCalendarUtil", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS94S1000000_43 aLambdaS94S1000000_43, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add ");
        sb.append(aLambdaS94S1000000_43.s0);
        sb.append(" failed, reason : ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("AnnounceCalendarUtil_tag", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS94S1000000_43 aLambdaS94S1000000_43, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete ");
        sb.append(aLambdaS94S1000000_43.s0);
        sb.append(" success");
        ALogger.i("AnnounceCalendarUtil_tag", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS94S1000000_43 aLambdaS94S1000000_43, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete ");
        sb.append(aLambdaS94S1000000_43.s0);
        sb.append(" failed, reason ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("AnnounceCalendarUtil_tag", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS94S1000000_43 aLambdaS94S1000000_43, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete ");
        sb.append(aLambdaS94S1000000_43.s0);
        sb.append(" failed, reason ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("AudienceAnnounceCalendarUtil", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS94S1000000_43 aLambdaS94S1000000_43, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add ");
        sb.append(aLambdaS94S1000000_43.s0);
        sb.append(" failed, reason : ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("AudienceAnnounceCalendarUtil", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS94S1000000_43 aLambdaS94S1000000_43, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete ");
        sb.append(aLambdaS94S1000000_43.s0);
        sb.append(" success");
        ALogger.i("AudienceAnnounceCalendarUtil", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS94S1000000_43 aLambdaS94S1000000_43, Object obj) {
        ICalendarManager.ErrorCode errorCode = (ICalendarManager.ErrorCode) obj;
        ALogger.i("AnnounceCalendarUtil_tag", errorCode.name());
        int i = C18AL.LIZ[errorCode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ToastUtil.centerToast(R.string.__res_0x7f118fab);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add ");
                sb.append(aLambdaS94S1000000_43.s0);
                sb.append(" failed, without permission");
                ALogger.i("AnnounceCalendarUtil_tag", StringBuilderCache.release(sb));
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f118fa7);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add ");
            sb2.append(aLambdaS94S1000000_43.s0);
            sb2.append(" success");
            ALogger.i("AnnounceCalendarUtil_tag", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS94S1000000_43 aLambdaS94S1000000_43, Object obj) {
        ICalendarManager.ErrorCode errorCode = (ICalendarManager.ErrorCode) obj;
        ALogger.i("AudienceAnnounceCalendarUtil", errorCode.name());
        int i = C18AM.LIZ[errorCode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ToastUtil.centerToast(R.string.__res_0x7f118fab);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add ");
                sb.append(aLambdaS94S1000000_43.s0);
                sb.append(" failed, without permission");
                ALogger.i("AudienceAnnounceCalendarUtil", StringBuilderCache.release(sb));
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f118fa7);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add ");
            sb2.append(aLambdaS94S1000000_43.s0);
            sb2.append(" success");
            ALogger.i("AudienceAnnounceCalendarUtil", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }
}
