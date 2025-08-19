package com.ss.android.ugc.aweme.lancet.jarvis;

import X.C0E4I;
import X.C0E4J;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1282220jMX;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CompoundButton;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class UserActionLancet {
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        C1261570ipE.LIZIZ();
        Origin.callVoid();
    }

    public static long getInteractionEventType(int i) {
        if (i != 4) {
            switch (i) {
                case 24:
                    return C1282220jMX.LJJIJ;
                case MotionEventCompat.AXIS_TILT /* 25 */:
                    return C1282220jMX.LJJIJIIJI;
                case 26:
                    return C1282220jMX.LJJIIZ;
                default:
                    return -1L;
            }
        }
        return C1282220jMX.LJJIIZI;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            new C0E4J((View) This.get(), onClickListener);
        }
        Origin.callVoid();
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            new C0E4I((View) This.get(), onLongClickListener);
        }
        Origin.callVoid();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), This.get().getClass().getName(), null);
        }
        return ((Boolean) Origin.call()).booleanValue();
    }
}
