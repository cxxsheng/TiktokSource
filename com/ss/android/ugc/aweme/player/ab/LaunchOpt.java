package com.ss.android.ugc.aweme.player.ab;

import X.AbstractC392501Xs;
import X.AbstractC392601Xt;
import X.AbstractC435801g1;
import X.C02EP;
import X.C02EQ;
import X.C02ER;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class LaunchOpt<T> {
    public static final C02EP Companion = new Object() { // from class: X.02EP
    };
    public final Lazy value$delegate;

    public abstract T abValue();

    public abstract T getDefValue();

    public abstract String kevaKey();

    public final T getValue() {
        return (T) this.value$delegate.getValue();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(kevaKey());
        sb.append(" -> ");
        sb.append(abValue());
        return StringBuilderCache.release(sb);
    }

    public LaunchOpt() {
        CopyOnWriteArrayList<Object> copyOnWriteArrayList = PlayerLaunchOpt.LIZ;
        if (PlayerLaunchOpt.LIZJ) {
            Task.callInBackground(new C02EQ(new Function0<Unit>(this) { // from class: com.ss.android.ugc.aweme.player.ab.PlayerLaunchOpt$add$1
                public final /* synthetic */ LaunchOpt<Object> $opt;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.$opt = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    CopyOnWriteArrayList<Object> copyOnWriteArrayList2 = PlayerLaunchOpt.LIZ;
                    PlayerLaunchOpt.LJ(this.$opt);
                    return Unit.INSTANCE;
                }
            }));
        } else {
            PlayerLaunchOpt.LIZ.add(this);
        }
        this.value$delegate = LazyKt__LazyJVMKt.lazy(new Function0<T>(this) { // from class: com.ss.android.ugc.aweme.player.ab.LaunchOpt$value$2
            public final /* synthetic */ LaunchOpt<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final T invoke() {
                return this.this$0.getKevaValue();
            }
        });
    }

    public final T getKevaValue() {
        CopyOnWriteArrayList<Object> copyOnWriteArrayList = PlayerLaunchOpt.LIZ;
        Intrinsics.checkNotNullParameter(this, "opt");
        if (this instanceof AbstractC392501Xs) {
            AbstractC392501Xs abstractC392501Xs = (AbstractC392501Xs) this;
            return (T) Boolean.valueOf(PlayerLaunchOpt.LIZJ().getBoolean(abstractC392501Xs.kevaKey(), abstractC392501Xs.getDefValue().booleanValue()));
        }
        if (this instanceof AbstractC392601Xt) {
            AbstractC392601Xt abstractC392601Xt = (AbstractC392601Xt) this;
            return (T) Integer.valueOf(PlayerLaunchOpt.LIZJ().getInt(abstractC392601Xt.kevaKey(), abstractC392601Xt.getDefValue().intValue()));
        }
        if (this instanceof C02ER) {
            C02ER c02er = (C02ER) this;
            return (T) Long.valueOf(PlayerLaunchOpt.LIZJ().getLong(c02er.kevaKey(), c02er.getDefValue().longValue()));
        }
        if (this instanceof AbstractC435801g1) {
            AbstractC435801g1 abstractC435801g1 = (AbstractC435801g1) this;
            return (T) PlayerLaunchOpt.LIZJ().getString(abstractC435801g1.kevaKey(), abstractC435801g1.getDefValue());
        }
        return getDefValue();
    }
}
