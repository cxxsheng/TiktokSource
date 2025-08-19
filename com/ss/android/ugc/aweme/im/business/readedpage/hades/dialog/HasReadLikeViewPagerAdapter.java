package com.ss.android.ugc.aweme.im.business.readedpage.hades.dialog;

import X.C1740710vI2;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class HasReadLikeViewPagerAdapter extends FragmentStatePagerAdapter {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final Map<Integer, String> f;
    public final Lazy g;
    public final Lazy h;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public final Fragment getItem(int i) {
        if (i >= this.f.size()) {
            return (Fragment) this.g.getValue();
        }
        String str = this.f.get(Integer.valueOf(i));
        if (Intrinsics.areEqual(str, "from_has_read")) {
            return (Fragment) this.g.getValue();
        }
        if (Intrinsics.areEqual(str, "from_like")) {
            return (Fragment) this.h.getValue();
        }
        return (Fragment) this.g.getValue();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) throws Resources.NotFoundException {
        String str;
        int size = this.f.size();
        int i2 = R.string.__res_0x7f114261;
        if (i < size && (str = this.f.get(Integer.valueOf(i))) != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -153596962) {
                if (iHashCode != 80448268) {
                    if (iHashCode == 361244944) {
                        str.equals("from_has_read");
                    }
                } else if (str.equals("from_like")) {
                    i2 = R.string.__res_0x7f1143a7;
                }
            } else if (str.equals("from_changed_picture")) {
                i2 = R.string.__res_0x7f113c2d;
            }
        }
        String string = C1740710vI2.LIZJ().getResources().getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HasReadLikeViewPagerAdapter(FragmentManager fm, int i, String from, String currentEmojiKey, String conversationId, String messageUuid, long j, Map<Integer, String> pageValue) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(currentEmojiKey, "currentEmojiKey");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(messageUuid, "messageUuid");
        Intrinsics.checkNotNullParameter(pageValue, "pageValue");
        this.a = i;
        this.b = currentEmojiKey;
        this.c = conversationId;
        this.d = messageUuid;
        this.e = j;
        this.f = pageValue;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 309));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 310));
    }
}
