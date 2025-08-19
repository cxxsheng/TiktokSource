package com.ss.android.ugc.aweme.forward.editdialog.quick;

import X.C03LO;
import X.C1656140t5d;
import X.C2238431CcY;
import X.C2238531Cci;
import X.C763260Tq5;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.ContentState;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.DialogState;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class QuickShareMobPresenter extends C2238531Cci {
    public long g;

    @Override // X.C2238531Cci
    public final void T(C1656140t5d c1656140t5d) {
        C763260Tq5 c763260Tq5;
        HashMap<String, String> map;
        super.T(c1656140t5d);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", 1);
        C1656140t5d c1656140t5d2 = this.c;
        if (c1656140t5d2 != null && (c763260Tq5 = c1656140t5d2.b) != null && (map = c763260Tq5.LJIIL) != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("quick_share_text_dialog_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareMobPresenter", "com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareMobPresenter", "mobDialogShow", "(Z)V", "0");
        this.g = System.currentTimeMillis();
    }

    @Override // X.C2238531Cci
    public final void observeVM(Fragment fragment) {
        MutableLiveData<ContentState> mutableLiveData;
        MutableLiveData<DialogState> mutableLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C2238431CcY c2238431CcY = this.f;
        if (c2238431CcY != null && (mutableLiveData2 = c2238431CcY.a) != null) {
            mutableLiveData2.observe(fragment, new C03LO(new ALambdaS932S0100000_48(this, 148)));
        }
        C2238431CcY c2238431CcY2 = this.f;
        if (c2238431CcY2 != null && (mutableLiveData = c2238431CcY2.e) != null) {
            mutableLiveData.observe(fragment, new C03LO(new ALambdaS932S0100000_48(this, 149)));
        }
    }
}
