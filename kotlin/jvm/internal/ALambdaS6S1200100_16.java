package kotlin.jvm.internal;

import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.install.page.LunaCustomInstallSuccessFragment;
import com.ss.android.ugc.aweme.dsp.luna.install.session.LunaSessionInstaller;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class ALambdaS6S1200100_16 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S1200100_16 aLambdaS6S1200100_16, Object obj) {
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS6S1200100_16.l1;
        long j = longRef.element - aLambdaS6S1200100_16.j3;
        longRef.element = j;
        if (j <= 0) {
            LunaCustomInstallSuccessFragment lunaCustomInstallSuccessFragment = (LunaCustomInstallSuccessFragment) aLambdaS6S1200100_16.l2;
            MusicLoggerUtil.LJJIJIIJI(lunaCustomInstallSuccessFragment.f, "auto_open_luna", lunaCustomInstallSuccessFragment.d);
            TextView textView = ((LunaCustomInstallSuccessFragment) aLambdaS6S1200100_16.l2).j;
            if (textView != null) {
                textView.setText(aLambdaS6S1200100_16.s0);
            }
            LunaSessionInstaller.LIZ();
            Disposable disposable = ((LunaCustomInstallSuccessFragment) aLambdaS6S1200100_16.l2).p;
            if (disposable != null) {
                disposable.dispose();
            }
            ((LunaCustomInstallSuccessFragment) aLambdaS6S1200100_16.l2).p = null;
        } else {
            TextView textView2 = ((LunaCustomInstallSuccessFragment) aLambdaS6S1200100_16.l2).j;
            if (textView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aLambdaS6S1200100_16.s0);
                sb.append((char) 65288);
                sb.append(((Ref.LongRef) aLambdaS6S1200100_16.l1).element);
                sb.append((char) 65289);
                textView2.setText(StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S1200100_16 aLambdaS6S1200100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS6S1200100_16.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS6S1200100_16.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", "edit_effect_page");
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS6S1200100_16.l1));
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS6S1200100_16.l1));
        creativeMobEvent.appendParam("effect_name", ((EffectPointModel) aLambdaS6S1200100_16.l2).getName());
        creativeMobEvent.appendParam("effect_id", ((EffectPointModel) aLambdaS6S1200100_16.l2).getKey());
        String str = aLambdaS6S1200100_16.s0;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("tab_name", str);
        creativeMobEvent.appendParam("duration", aLambdaS6S1200100_16.j3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S1200100_16 aLambdaS6S1200100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS6S1200100_16.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS6S1200100_16.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", "edit_effect_page");
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS6S1200100_16.l1));
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS6S1200100_16.l1));
        creativeMobEvent.appendParam("effect_name", ((EffectPointModel) aLambdaS6S1200100_16.l2).getName());
        creativeMobEvent.appendParam("effect_id", ((EffectPointModel) aLambdaS6S1200100_16.l2).getKey());
        String str = aLambdaS6S1200100_16.s0;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("tab_name", str);
        creativeMobEvent.appendParam("duration", aLambdaS6S1200100_16.j3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1200100_16(Ref.LongRef longRef, long j, LunaCustomInstallSuccessFragment lunaCustomInstallSuccessFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = longRef;
        this.j3 = j;
        this.l2 = lunaCustomInstallSuccessFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1200100_16(VideoPublishEditModel videoPublishEditModel, EffectPointModel effectPointModel, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.l2 = effectPointModel;
        this.s0 = str;
        this.j3 = j;
    }
}
