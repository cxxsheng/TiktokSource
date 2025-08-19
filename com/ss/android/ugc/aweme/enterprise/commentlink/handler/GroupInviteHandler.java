package com.ss.android.ugc.aweme.enterprise.commentlink.handler;

import X.AbstractC1377070lpW;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes24.dex */
public final class GroupInviteHandler extends AbstractC1377070lpW {
    public String LJ;
    public String LJI;
    public String LJFF = "";
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(255));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(254));
    public final Function1<Boolean, Unit> LJIIIZ = (GroupInviteHandler$enterGroupCallback$1) new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.enterprise.commentlink.handler.GroupInviteHandler$enterGroupCallback$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            String str;
            boolean zBooleanValue = bool.booleanValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter group ");
            if (zBooleanValue) {
                str = "success";
            } else {
                str = "fail";
            }
            sb.append(str);
            String message = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(message, "message");
            return Unit.INSTANCE;
        }
    };

    @Override // X.AbstractC1377070lpW
    public final void LIZ() {
        String str = this.LJ;
        if (str == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.LJII.getValue(), null, null, new GroupInviteHandler$handle$1$1(this, str, null), 3, null);
    }

    @Override // X.AbstractC1377070lpW
    public final void LIZIZ() {
        String str;
        String string;
        LinkData linkData = this.LIZLLL;
        String string2 = null;
        if (linkData != null) {
            str = linkData.webUrl;
        } else {
            str = null;
        }
        this.LJ = str;
        Bundle bundle = this.LIZIZ;
        if (bundle == null || (string = bundle.getString("aweme_id")) == null) {
            string = "";
        }
        this.LJFF = string;
        Bundle bundle2 = this.LIZIZ;
        if (bundle2 != null) {
            string2 = bundle2.getString("group_apply_enter_from");
        }
        this.LJI = string2;
    }
}
