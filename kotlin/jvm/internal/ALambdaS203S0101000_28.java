package kotlin.jvm.internal;

import X.C1316930kGW;
import X.C1318090kIO;
import X.C1318310kIk;
import X.C1325480kUJ;
import X.C1849320y7D;
import X.C1857550yKU;
import X.C1866710yZG;
import X.C1I88;
import X.InterfaceC1325790kUo;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.strategy.config.ServerConfigProvider;
import com.ss.android.ugc.aweme.message.model.GiftStatisticsStruct;
import com.ss.android.ugc.aweme.notification.UrgeDetailActivityV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* loaded from: classes22.dex */
public class ALambdaS203S0101000_28 extends Lambda implements Function2 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS203S0101000_28(ServerConfigProvider serverConfigProvider, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = serverConfigProvider;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS203S0101000_28(int i, UrgeDetailActivityV2 urgeDetailActivityV2, int i2) {
        super(2);
        this.$t = i2;
        this.i1 = i;
        this.l0 = urgeDetailActivityV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS203S0101000_28 aLambdaS203S0101000_28, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        C1318090kIO rule = (C1318090kIO) obj2;
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (rule.LJI()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("【系统提醒蒙层】配置无效 idx=");
            sb.append(iIntValue);
            sb.append(", rule=");
            sb.append(rule);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("system_mask-remind_type=");
        sb2.append(aLambdaS203S0101000_28.i1);
        sb2.append('-');
        sb2.append(iIntValue);
        return new C1318310kIk(aLambdaS203S0101000_28.i1, iIntValue, StringBuilderCache.release(sb2), 0.0d, rule.LJFF(), rule.LIZIZ(), rule.LJ(), rule.LIZ(), rule.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS203S0101000_28 aLambdaS203S0101000_28, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        C1318090kIO rule = (C1318090kIO) obj2;
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (rule.LJI()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("【系统阈值Push】配置无效 idx=");
            sb.append(iIntValue);
            sb.append(", rule=");
            sb.append(rule);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("system_push-remind_type=");
        sb2.append(aLambdaS203S0101000_28.i1);
        sb2.append('-');
        sb2.append(iIntValue);
        return new C1318310kIk(aLambdaS203S0101000_28.i1, iIntValue, StringBuilderCache.release(sb2), 0.0d, rule.LJFF(), rule.LIZIZ(), rule.LJ(), rule.LIZ(), rule.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS203S0101000_28 aLambdaS203S0101000_28, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        C1318090kIO rule = (C1318090kIO) obj2;
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (rule.LJI()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("【时间管理天级别半弹窗】配置无效 idx=");
            sb.append(iIntValue);
            sb.append(", rule=");
            sb.append(rule);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("day_dialog-remind_type=");
        sb2.append(aLambdaS203S0101000_28.i1);
        sb2.append('-');
        sb2.append(iIntValue);
        return new C1318310kIk(aLambdaS203S0101000_28.i1, iIntValue, StringBuilderCache.release(sb2), 0.0d, rule.LJFF(), rule.LIZIZ(), rule.LJ(), rule.LIZ(), rule.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS203S0101000_28 aLambdaS203S0101000_28, Object obj, Object obj2) throws JSONException {
        Integer numValueOf;
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        final boolean zIsRecording = loadServiceByUser.configService().shortVideoConfig().isRecording();
        int i = aLambdaS203S0101000_28.i1;
        if (i == R.id.cme) {
            ((UrgeDetailActivityV2) aLambdaS203S0101000_28.l0).a4(zIsRecording);
            ((UrgeDetailActivityV2) aLambdaS203S0101000_28.l0).c4();
        } else if (i == R.id.cim) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            final boolean zHasLivePermission = platformAbility.getLiveApi().hasLivePermission();
            if (zHasLivePermission) {
                ((UrgeDetailActivityV2) aLambdaS203S0101000_28.l0).Z3(zIsRecording);
            } else {
                UrgeDetailActivityV2 urgeDetailActivityV2 = (UrgeDetailActivityV2) aLambdaS203S0101000_28.l0;
                if (!urgeDetailActivityV2.k) {
                    urgeDetailActivityV2.k = true;
                    InterfaceC1325790kUo liveApi = platformAbility.getLiveApi();
                    final UrgeDetailActivityV2 urgeDetailActivityV22 = (UrgeDetailActivityV2) aLambdaS203S0101000_28.l0;
                    liveApi.LIZIZ(new C1I88() { // from class: X.0kUn
                        @Override // X.C1I88
                        public final void onFailed() {
                            UrgeDetailActivityV2 urgeDetailActivityV23 = urgeDetailActivityV22;
                            urgeDetailActivityV23.k = false;
                            urgeDetailActivityV23.a4(zIsRecording);
                        }

                        @Override // X.C1I88
                        public final void onSuccess() throws JSONException {
                            UrgeDetailActivityV2 urgeDetailActivityV23 = urgeDetailActivityV22;
                            urgeDetailActivityV23.k = false;
                            if (zHasLivePermission) {
                                urgeDetailActivityV23.Z3(zIsRecording);
                            } else {
                                urgeDetailActivityV23.a4(zIsRecording);
                            }
                        }
                    });
                }
            }
            UrgeDetailActivityV2 urgeDetailActivityV23 = (UrgeDetailActivityV2) aLambdaS203S0101000_28.l0;
            urgeDetailActivityV23.getClass();
            User userLIZ = C1857550yKU.LIZ();
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI(platformAbility.getLegacy().LJJIJIL(), userLIZ.getUid());
            c1849320y7D.LJJIFFI("previous_page", urgeDetailActivityV23.a);
            C1325480kUJ c1325480kUJ = urgeDetailActivityV23.e;
            C1325480kUJ c1325480kUJ2 = null;
            if (c1325480kUJ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                c1325480kUJ = null;
            }
            c1849320y7D.LJJIFFI("total_reward_users", String.valueOf(c1325480kUJ.LJJJJZI().LJ()));
            C1325480kUJ c1325480kUJ3 = urgeDetailActivityV23.e;
            if (c1325480kUJ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                c1325480kUJ3 = null;
            }
            GiftStatisticsStruct giftStatisticsStructLIZJ = c1325480kUJ3.LJJJJZI().LIZJ();
            if (giftStatisticsStructLIZJ != null) {
                numValueOf = Integer.valueOf(giftStatisticsStructLIZJ.LIZ());
            } else {
                numValueOf = null;
            }
            c1849320y7D.LJJIFFI("total_reward_money", String.valueOf(numValueOf));
            C1325480kUJ c1325480kUJ4 = urgeDetailActivityV23.e;
            if (c1325480kUJ4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                c1325480kUJ2 = c1325480kUJ4;
            }
            c1849320y7D.LJJIFFI("total_urge_users", String.valueOf(c1325480kUJ2.LJJJJZI().LJI()));
            c1849320y7D.LJJIFFI("enter_from", "urge_page");
            C1866710yZG.LJFF("livesdk_urge_update_page_live_take_click", c1849320y7D.builder());
        }
        return Unit.INSTANCE;
    }
}
