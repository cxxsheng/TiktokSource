package com.ss.android.ugc.aweme.following.refactor.blocks;

import X.AbstractC19460410y7;
import X.C19460210y5;
import X.C19460310y6;
import X.C19460910yC;
import X.C19461010yD;
import X.C19461910yM;
import X.C19463010yX;
import X.InterfaceC19460610y9;
import X.InterfaceC716140RwH;
import Y.ACListenerS18S0200000_4;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public class BackGroundCellBlock extends AbstractC19460410y7<C19463010yX, C19461910yM> implements InterfaceC716140RwH {
    public final TextView LJIIIZ;
    public final TextView LJIIJ;

    @Override // X.InterfaceC19460510y8
    public final String getTag() {
        return "background_block";
    }

    @Override // X.AbstractC19460410y7
    public void LJ() {
        C19461010yD c19461010yD;
        LifecycleOwner lifecycleOwner = this.LIZLLL;
        if (lifecycleOwner != null && (c19461010yD = this.LJ) != null) {
            c19461010yD.LIZIZ(lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.BackGroundCellBlock$init$1$1
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((C19460910yC) obj).LJIIJ);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C19460910yC) obj).LJIIJ = ((Number) obj2).intValue();
                }
            }, new ALambdaS922S0100000_38(this, 384));
        }
    }

    @Override // X.AbstractC19460410y7
    public void LIZIZ(C19463010yX data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS18S0200000_4(this, data, 167));
    }

    @Override // X.InterfaceC716140RwH
    public final void LIZ(User item) {
        String str;
        Map<String, String> map;
        String str2;
        String str3;
        Long lValueOf;
        C19460910yC c19460910yCLIZ;
        User user;
        User user2;
        User user3;
        Intrinsics.checkNotNullParameter(item, "item");
        C19461910yM c19461910yM = (C19461910yM) this.LIZIZ;
        Pair<Boolean, String> pair = null;
        if (c19461910yM == null || (str = c19461910yM.LIZIZ) == null) {
            str = "";
        }
        if (c19461910yM != null) {
            map = c19461910yM.LIZ;
        } else {
            map = null;
        }
        LJIIIIZZ(item, str, map);
        C19460210y5 c19460210y5 = this.LJFF;
        if (c19460210y5 != null) {
            str2 = c19460210y5.LIZ;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "following")) {
            T t2 = this.LJII;
            if (t2 != 0) {
                Map<Integer, String> map2 = C19460310y6.LIZ;
                User user4 = t2.LIZ;
                C19460210y5 c19460210y52 = this.LJFF;
                if (c19460210y52 != null) {
                    str3 = c19460210y52.LIZ;
                } else {
                    str3 = null;
                }
                Integer numValueOf = Integer.valueOf(t2.LIZIZ + 1);
                T t3 = this.LJII;
                if (t3 == 0 || (((user = t3.LIZ) != null && user.isCache) || t3 == 0 || (user2 = t3.LIZ) == null || user2.roomId <= 0 || t3 == 0 || (user3 = t3.LIZ) == null)) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(user3.roomId);
                }
                C19461010yD c19461010yD = this.LJ;
                if (c19461010yD != null && (c19460910yCLIZ = c19461010yD.LIZ()) != null) {
                    pair = c19460910yCLIZ.LJ;
                }
                C19460310y6.LJIJ(user4, str3, numValueOf, lValueOf, "others", pair);
            }
            Map<Integer, String> map3 = C19460310y6.LIZ;
            C19460310y6.LJJI("click");
        }
    }

    public static CharSequence LJIIIZ(TextView textView, CharSequence charSequence) {
        CharSequence text;
        if (textView != null && textView.getVisibility() == 0 && (text = textView.getText()) != null && !StringsKt__StringsKt.isBlank(text)) {
            if (StringsKt__StringsKt.isBlank(charSequence)) {
                return text;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) charSequence);
            sb.append(',');
            sb.append((Object) text);
            return StringBuilderCache.release(sb);
        }
        return charSequence;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackGroundCellBlock(View view, C19461910yM config, InterfaceC19460610y9 interfaceC19460610y9) {
        super(view, config, interfaceC19460610y9);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIIIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.txt_desc);
        this.LJIIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._3pz_res_0x7f0ac0e0);
    }
}
