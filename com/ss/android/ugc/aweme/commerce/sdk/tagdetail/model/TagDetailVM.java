package com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model;

import X.C20631915ha;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.api.TagDetailRelatedVideoResponse;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observer;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.ALambdaS926S0100000_42;

/* loaded from: classes38.dex */
public final class TagDetailVM extends JediViewModel<TagDetailState> {
    public int a;
    public String g;
    public Observer<TagDetailRelatedVideoResponse> h;
    public int i;
    public boolean k;
    public final LinkedList<C20631915ha> b = new LinkedList<>();
    public boolean c = true;
    public String d = "";
    public int e = 1;
    public String f = "";
    public long j = -1;

    public static String Yk1(int i) {
        return i != 1 ? i != 2 ? "" : Constants.PHONE_BRAND : "good";
    }

    public final void Zk1() {
        withState(new ALambdaS926S0100000_42(this, 188));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new TagDetailState(null, false, true, 0, new ArrayList(), null, false, null, false, false, false, false, new ArrayList());
    }
}
