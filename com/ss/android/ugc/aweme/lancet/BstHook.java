package com.ss.android.ugc.aweme.lancet;

import X.C822100W6r;
import X.C822130W6u;
import X.C823730WCy;
import X.ViewOnClickListenerC823720WCx;
import android.app.Activity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import com.bytedance.android.btm.api.BtmSDK;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class BstHook {
    /* JADX WARN: Multi-variable type inference failed */
    public AdapterView.OnItemClickListener getOnItemClickListener() {
        AdapterView.OnItemClickListener onItemClickListener;
        AdapterView.OnItemClickListener onItemClickListener2 = (AdapterView.OnItemClickListener) Origin.call();
        if ((onItemClickListener2 instanceof C823730WCy) && (onItemClickListener = (AdapterView.OnItemClickListener) ((C822130W6u) onItemClickListener2).a) != null) {
            return onItemClickListener;
        }
        return onItemClickListener2;
    }

    public void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop((Activity) This.get());
        Origin.callVoid();
    }

    public void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop((Activity) This.get());
        Origin.callVoid();
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        This.get();
        new C822100W6r(onCheckedChangeListener);
        Origin.callVoid();
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        This.get();
        new ViewOnClickListenerC823720WCx(onClickListener);
        Origin.callVoid();
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        This.get();
        new C823730WCy(onItemClickListener);
        Origin.callVoid();
    }
}
