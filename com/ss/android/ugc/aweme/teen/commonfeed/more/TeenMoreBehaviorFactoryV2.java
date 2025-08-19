package com.ss.android.ugc.aweme.teen.commonfeed.more;

import X.C1308640k39;
import X.C1309020k3l;
import X.C1309730k4u;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.more.ui.TeenClickMoreFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS97S0110000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenMoreBehaviorFactoryV2 {
    public final TeenClickMoreFragment LIZ;
    public final C1309020k3l LIZIZ;
    public final Lazy LIZJ;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List<C1309730k4u> LIZ() {
        C1309730k4u c1309730k4u;
        boolean z;
        String string;
        int i;
        ArrayList<String> arrayList = this.LIZIZ.LIZ;
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            switch (next.hashCode()) {
                case -934521548:
                    if (!next.equals("report")) {
                        break;
                    } else {
                        String string2 = this.LIZ.getString(R.string.__res_0x7f118aa2);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        c1309730k4u = new C1309730k4u(string2, "report", R.color.TextReverse, R.drawable.__res_0x7f083013, new ALambdaS912S0100000_28(this, 427));
                        arrayList2.add(c1309730k4u);
                        break;
                    }
                case 3059573:
                    if (!next.equals("copy") || !C1308640k39.LIZ()) {
                        break;
                    } else {
                        c1309730k4u = new C1309730k4u(UiExtKt.LJIILJJIL(R.string.__res_0x7f11889b), "copy", R.color.TextReverse, R.drawable.__res_0x7f085dd8, new ALambdaS912S0100000_28(this, 425));
                        arrayList2.add(c1309730k4u);
                        break;
                    }
                case 93832333:
                    if (!next.equals("block")) {
                        break;
                    } else {
                        User user = this.LIZIZ.LIZJ;
                        if (user != null && !ModelExtKt.LJII(user)) {
                            z = true;
                            string = this.LIZ.getString(R.string.__res_0x7f118807);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            i = R.drawable.__res_0x7f082c64;
                        } else {
                            z = false;
                            string = this.LIZ.getString(R.string.__res_0x7f118a67);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            i = R.drawable.__res_0x7f082c5e;
                        }
                        c1309730k4u = new C1309730k4u(string, "block", R.color.TextReverse, i, new ALambdaS97S0110000_28(this, z, 4));
                        arrayList2.add(c1309730k4u);
                        break;
                    }
                    break;
                case 632182828:
                    if (!next.equals("speed_play")) {
                        break;
                    } else {
                        c1309730k4u = new C1309730k4u(UiExtKt.LJIILJJIL(R.string.__res_0x7f1188a1), "speed_play", R.color.TextReverse, R.drawable.__res_0x7f082ef2, null);
                        arrayList2.add(c1309730k4u);
                        break;
                    }
                case 1661180868:
                    if (!next.equals("auto_play")) {
                        break;
                    } else {
                        c1309730k4u = new C1309730k4u(UiExtKt.LJIILJJIL(R.string.__res_0x7f11889d), "auto_play", R.color.TextReverse, R.drawable.__res_0x7f082e48, new ALambdaS912S0100000_28(this, 424));
                        arrayList2.add(c1309730k4u);
                        break;
                    }
                case 1671642405:
                    if (!next.equals("dislike")) {
                        break;
                    } else {
                        String string3 = this.LIZ.getString(R.string.__res_0x7f118a73);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        c1309730k4u = new C1309730k4u(string3, "dislike", R.color.TextReverse, R.drawable.__res_0x7f085ddb, new ALambdaS912S0100000_28(this, 426));
                        arrayList2.add(c1309730k4u);
                        break;
                    }
            }
        }
        return arrayList2;
    }

    public TeenMoreBehaviorFactoryV2(TeenClickMoreFragment fragment, C1309020k3l data) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = fragment;
        this.LIZIZ = data;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 735));
    }
}
