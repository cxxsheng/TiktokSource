package com.ss.ugc.android.editor.track.fuctiontrack.audio;

import X.AbstractC726070STi;
import X.C0SW1;
import X.C726100STl;
import X.C726130STo;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioItemHolder extends AbstractC726070STi<AudioItemView> implements LifecycleOwner {
    public static final int j = C0SW1.LIZ(1.0f);
    public static final float k = C0SW1.LIZ(4.0f);
    public static final float l = C0SW1.LIZ(2.0f);

    /* renamed from: m, reason: collision with root package name */
    public static final float f14151m = C0SW1.LIZLLL(8.0f);
    public static final float n = C0SW1.LIZ(8.0f);
    public static final float o = C0SW1.LIZLLL(12.0f);
    public static int p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#11862F");
    public static int q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ECC66B");
    public static final int r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#5251A7");
    public static final int s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED8ACE");

    /* renamed from: t, reason: collision with root package name */
    public static final int f14152t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#306A92");
    public final boolean d;
    public final AudioItemView e;
    public boolean f;
    public boolean g;
    public Type h;
    public final Lazy i;

    @Override // X.AbstractC726070STi
    public final View LJIIIZ() {
        return this.e;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type MUSIC;
        public static final Type RECORD;
        public static final Type SOUND_EFFECT;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("MUSIC", 0);
            MUSIC = type;
            Type type2 = new Type("RECORD", 1);
            RECORD = type2;
            Type type3 = new Type("SOUND_EFFECT", 2);
            SOUND_EFFECT = type3;
            Type[] typeArr = {type, type2, type3};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return (Lifecycle) this.i.getValue();
    }

    @Override // X.AbstractC726070STi, X.C0STW
    public final int LJI() {
        if (C726100STl.LIZJ[this.h.ordinal()] == 1) {
            return R.drawable.__res_0x7f080ddb;
        }
        return R.drawable.__res_0x7f080dda;
    }

    @Override // X.AbstractC726070STi, X.C0STW
    public final TrackStyle LIZLLL(TrackStyle currentStyle) {
        Intrinsics.checkNotNullParameter(currentStyle, "currentStyle");
        if (this.d) {
            int i = C726100STl.LIZIZ[currentStyle.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return TrackStyle.CLIP;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return TrackStyle.NONE;
            }
            return TrackStyle.CLIP;
        }
        return super.LIZLLL(currentStyle);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    @Override // X.AbstractC726070STi, X.C0STW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSegment(com.bytedance.ies.nle.editor_jni.NLETrackSlot r3) {
        /*
            r2 = this;
            java.lang.String r0 = "slot"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView r1 = r2.e
            boolean r0 = r2.f
            r1.setDrawStartDivider(r0)
            com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView r1 = r2.e
            boolean r0 = r2.g
            r1.setDrawEndDivider(r0)
            boolean r0 = X.C0SKQ.LIZ(r3)
            if (r0 != 0) goto L3b
            com.bytedance.ies.nle.editor_jni.NLESegment r0 = r3.LJJLIIIJILLIZJL()
            com.bytedance.ies.nle.editor_jni.NLEResourceNode r0 = r0.getResource()
            if (r0 == 0) goto L42
            com.bytedance.ies.nle.editor_jni.NLEResType r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto L42
            int[] r1 = X.C726100STl.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L3f
            r0 = 2
            if (r1 != r0) goto L42
            com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemHolder$Type r0 = com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemHolder.Type.SOUND_EFFECT
        L39:
            r2.h = r0
        L3b:
            super.setSegment(r3)
            return
        L3f:
            com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemHolder$Type r0 = com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemHolder.Type.RECORD
            goto L39
        L42:
            com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemHolder$Type r0 = com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemHolder.Type.MUSIC
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemHolder.setSegment(com.bytedance.ies.nle.editor_jni.NLETrackSlot):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioItemHolder(Context activity, boolean z, boolean z2) {
        AudioItemView audioItemView;
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.d = z;
        if (z) {
            audioItemView = new C726130STo(activity, z2);
        } else {
            audioItemView = new AudioItemView(activity);
        }
        this.e = audioItemView;
        this.f = true;
        this.g = true;
        this.h = Type.MUSIC;
        Integer num = ThemeStore.LJIIJ().LJIIZILJ;
        if (num != null) {
            q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, num.intValue());
        }
        Integer num2 = ThemeStore.LJIIJ().LJIJ;
        if (num2 != null) {
            p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, num2.intValue());
        }
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1397));
    }
}
