package com.ss.android.ugc.aweme.flowfeed.utils;

import Y.AObjectS501S0100000_21;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class m<T> implements Observer {
    public final /* synthetic */ Aweme a;
    public final /* synthetic */ Function0<Unit> b;

    public m(Aweme aweme, AObjectS501S0100000_21 aObjectS501S0100000_21) {
        this.a = aweme;
        this.b = aObjectS501S0100000_21;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String aid;
        String str = (String) obj;
        Aweme aweme = this.a;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(aid, str)) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            Aweme aweme2 = this.a;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (iAwemeServiceLJIJI.getAwemeById(aid2) == null) {
                AwemeService.LJIJI().LLIIIZ(this.a);
            }
            Function0<Unit> function0 = this.b;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
