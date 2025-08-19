package com.ss.android.ugc.aweme.sticker.slideslip.rv;

import X.C0QNC;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class SlipEffect {
    public /* synthetic */ SlipEffect(int i) {
        this();
    }

    /* loaded from: classes2.dex */
    public static final class SlipAIResult extends SlipEffect implements C0QNC {
        public final int LIZ;
        public final SlipAIResultType LIZIZ;
        public final Effect LIZJ;
        public final String LIZLLL;
        public String LJ;
        public final boolean LJFF;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SlipAIResult)) {
                return false;
            }
            SlipAIResult slipAIResult = (SlipAIResult) obj;
            return this.LIZ == slipAIResult.LIZ && this.LIZIZ == slipAIResult.LIZIZ && Intrinsics.areEqual(this.LIZJ, slipAIResult.LIZJ) && Intrinsics.areEqual(this.LIZLLL, slipAIResult.LIZLLL) && Intrinsics.areEqual(this.LJ, slipAIResult.LJ) && this.LJFF == slipAIResult.LJFF;
        }

        public final int hashCode() {
            int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
            String str = this.LJ;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJFF ? 1231 : 1237);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SlipAIResult(index=");
            sb.append(this.LIZ);
            sb.append(", type=");
            sb.append(this.LIZIZ);
            sb.append(", effect=");
            sb.append(this.LIZJ);
            sb.append(", tabName=");
            sb.append(this.LIZLLL);
            sb.append(", imgPath=");
            sb.append(this.LJ);
            sb.append(", blur=");
            sb.append(this.LJFF);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // X.C0QNC
        public Effect getEffect() {
            return this.LIZJ;
        }

        public final String getImgPath() {
            return this.LJ;
        }

        @Override // X.C0QNC
        public final String getTabName() {
            return this.LIZLLL;
        }

        public final SlipAIResultType getType() {
            return this.LIZIZ;
        }

        public final void setImgPath(String str) {
            this.LJ = str;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SlipAIResult(int i, SlipAIResultType type, Effect effect, String tabName, String str, boolean z) {
            super(0);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(effect, "effect");
            Intrinsics.checkNotNullParameter(tabName, "tabName");
            this.LIZ = i;
            this.LIZIZ = type;
            this.LIZJ = effect;
            this.LIZLLL = tabName;
            this.LJ = str;
            this.LJFF = z;
        }

        public static SlipAIResult copy$default(SlipAIResult slipAIResult, int i, SlipAIResultType slipAIResultType, Effect effect, String str, String str2, boolean z, int i2, Object obj) {
            boolean z2 = z;
            String str3 = str2;
            String tabName = str;
            Effect effect2 = effect;
            SlipAIResultType type = slipAIResultType;
            int i3 = i;
            if ((i2 & 1) != 0) {
                i3 = slipAIResult.LIZ;
            }
            if ((i2 & 2) != 0) {
                type = slipAIResult.LIZIZ;
            }
            if ((i2 & 4) != 0) {
                effect2 = slipAIResult.LIZJ;
            }
            if ((i2 & 8) != 0) {
                tabName = slipAIResult.LIZLLL;
            }
            if ((i2 & 16) != 0) {
                str3 = slipAIResult.LJ;
            }
            if ((i2 & 32) != 0) {
                z2 = slipAIResult.LJFF;
            }
            slipAIResult.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(effect2, "effect");
            Intrinsics.checkNotNullParameter(tabName, "tabName");
            return new SlipAIResult(i3, type, effect2, tabName, str3, z2);
        }
    }

    /* loaded from: classes11.dex */
    public static final class SlipHotEffect extends SlipEffect implements C0QNC {
        public final Effect LIZ;
        public final String LIZIZ;

        public final Object[] LIZIZ() {
            return new Object[]{this.LIZ, this.LIZIZ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SlipHotEffect) {
                return CheckNpe.checkEqual(((SlipHotEffect) obj).LIZIZ(), LIZIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("SlipEffect$SlipHotEffect:%s,%s", LIZIZ());
        }

        @Override // X.C0QNC
        public final Effect getEffect() {
            return this.LIZ;
        }

        @Override // X.C0QNC
        public final String getTabName() {
            return this.LIZIZ;
        }

        public static SlipHotEffect LIZ(SlipHotEffect slipHotEffect) {
            Effect effect = slipHotEffect.LIZ;
            String tabName = slipHotEffect.LIZIZ;
            slipHotEffect.getClass();
            Intrinsics.checkNotNullParameter(effect, "effect");
            Intrinsics.checkNotNullParameter(tabName, "tabName");
            return new SlipHotEffect(effect, tabName);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SlipHotEffect(Effect effect, String tabName) {
            super(0);
            Intrinsics.checkNotNullParameter(effect, "effect");
            Intrinsics.checkNotNullParameter(tabName, "tabName");
            this.LIZ = effect;
            this.LIZIZ = tabName;
        }
    }

    /* loaded from: classes11.dex */
    public static final class SlipUnusableEffect extends SlipEffect implements C0QNC {
        public final Effect LIZ;
        public final String LIZIZ;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SlipUnusableEffect) {
                return CheckNpe.checkEqual(((SlipUnusableEffect) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("SlipEffect$SlipUnusableEffect:%s,%s", LIZ());
        }

        @Override // X.C0QNC
        public final Effect getEffect() {
            return this.LIZ;
        }

        @Override // X.C0QNC
        public final String getTabName() {
            return this.LIZIZ;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SlipUnusableEffect(Effect effect) {
            super(0);
            Intrinsics.checkNotNullParameter(effect, "effect");
            this.LIZ = effect;
            this.LIZIZ = "insert_Effect";
        }
    }

    public SlipEffect() {
    }
}
