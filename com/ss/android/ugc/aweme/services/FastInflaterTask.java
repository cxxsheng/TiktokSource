package com.ss.android.ugc.aweme.services;

import X.C19514011Gd;
import X.C1HNH;
import X.C1HNQ;
import X.C1HNS;
import X.C1HNW;
import X.InterfaceC2360881HNb;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.inflate.NitaFullInflaterOpt;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes48.dex */
public class FastInflaterTask implements LegoTask {
    public static void reportInit(boolean z, long j, int i, String str) {
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    public static final class AppCompatButton_FCreator implements C1HNW {
        public AppCompatButton_FCreator() {
        }

        @Override // X.C1HNW
        public View createView(LayoutInflater layoutInflater, Context context, AttributeSet attributeSet) {
            return new AppCompatButton(context, attributeSet);
        }
    }

    public static final class AppCompatCheckBox_FCreator implements C1HNW {
        public AppCompatCheckBox_FCreator() {
        }

        @Override // X.C1HNW
        public View createView(LayoutInflater layoutInflater, Context context, AttributeSet attributeSet) {
            return new AppCompatCheckBox(context, attributeSet);
        }
    }

    public static final class AppCompatImageView_FCreator implements C1HNW {
        public AppCompatImageView_FCreator() {
        }

        @Override // X.C1HNW
        public View createView(LayoutInflater layoutInflater, Context context, AttributeSet attributeSet) {
            return new AppCompatImageView(context, attributeSet);
        }
    }

    public static final class AppCompatTextView_FCreator implements C1HNW {
        public AppCompatTextView_FCreator() {
        }

        @Override // X.C1HNW
        public View createView(LayoutInflater layoutInflater, Context context, AttributeSet attributeSet) {
            return new AppCompatTextView(context, attributeSet);
        }
    }

    public static final class ConstraintLayout_FCreator implements C1HNW {
        public ConstraintLayout_FCreator() {
        }

        @Override // X.C1HNW
        public View createView(LayoutInflater layoutInflater, Context context, AttributeSet attributeSet) {
            return new ConstraintLayout(context, attributeSet);
        }
    }

    public static final class FrameLayout_FCreator implements C1HNW {
        public FrameLayout_FCreator() {
        }

        @Override // X.C1HNW
        public View createView(LayoutInflater layoutInflater, Context context, AttributeSet attributeSet) {
            return new FrameLayout(context, attributeSet);
        }
    }

    public static final class LinearLayout_FCreator implements C1HNW {
        public LinearLayout_FCreator() {
        }

        @Override // X.C1HNW
        public View createView(LayoutInflater layoutInflater, Context context, AttributeSet attributeSet) {
            return new LinearLayout(context, attributeSet);
        }
    }

    public static final class RelativeLayout_FCreator implements C1HNW {
        public RelativeLayout_FCreator() {
        }

        @Override // X.C1HNW
        public View createView(LayoutInflater layoutInflater, Context context, AttributeSet attributeSet) {
            return new RelativeLayout(context, attributeSet);
        }
    }

    public static final class ViewStub_FCreator implements C1HNW {
        public ViewStub_FCreator() {
        }

        @Override // X.C1HNW
        public View createView(LayoutInflater layoutInflater, Context context, AttributeSet attributeSet) {
            ViewStub viewStub = new ViewStub(context, attributeSet);
            viewStub.setLayoutInflater(layoutInflater.cloneInContext(context));
            return viewStub;
        }
    }

    public static final class View_FCreator implements C1HNW {
        public View_FCreator() {
        }

        @Override // X.C1HNW
        public View createView(LayoutInflater layoutInflater, Context context, AttributeSet attributeSet) {
            return new View(context, attributeSet);
        }
    }

    public static Map<String, C1HNW> getViewCreators() {
        System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("View", new View_FCreator());
        map.put("ViewStub", new ViewStub_FCreator());
        map.put("LinearLayout", new LinearLayout_FCreator());
        map.put("FrameLayout", new FrameLayout_FCreator());
        map.put("RelativeLayout", new RelativeLayout_FCreator());
        map.put("androidx.appcompat.widget.AppCompatTextView", new AppCompatTextView_FCreator());
        map.put("androidx.appcompat.widget.AppCompatImageView", new AppCompatImageView_FCreator());
        map.put("androidx.appcompat.widget.AppCompatCheckBox", new AppCompatCheckBox_FCreator());
        map.put("androidx.appcompat.widget.AppCompatButton", new AppCompatButton_FCreator());
        map.put("androidx.constraintlayout.widget.ConstraintLayout", new ConstraintLayout_FCreator());
        return map;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public void run(Context context) {
        C1HNQ.LIZJ = 16;
        C1HNQ.LIZLLL = 33;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setupApi [");
        sb.append(16);
        sb.append(", ");
        sb.append(33);
        sb.append("], Api: ");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        C1HNS.LIZIZ(StringBuilderCache.release(sb));
        C1HNQ.LIZ = true;
        C1HNQ.LIZIZ = false;
        boolean z = C1HNQ.LJ;
        C1HNQ.LJ = true;
        C1HNQ.LJFF = true;
        C1HNQ.LJI = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setup [repeat: ");
        sb2.append(z);
        sb2.append("][lockOpt: ");
        sb2.append(true);
        sb2.append(", createOpt: ");
        sb2.append(true);
        sb2.append(", api: ");
        sb2.append(i);
        sb2.append("]");
        C1HNS.LIZIZ(StringBuilderCache.release(sb2));
        InterfaceC2360881HNb interfaceC2360881HNb = new InterfaceC2360881HNb() { // from class: X.1HNY
        };
        if (C1HNH.LIZJ == null) {
            C1HNH.LIZJ = interfaceC2360881HNb;
        }
        ((HashMap) C19514011Gd.LIZ).putAll(getViewCreators());
        System.currentTimeMillis();
        if ((C1HNQ.LJFF || C1HNQ.LJI) && i >= C1HNQ.LIZJ && i <= C1HNQ.LIZLLL) {
            if (C1HNH.LIZLLL == null) {
                synchronized (C1HNH.class) {
                    if (C1HNH.LIZLLL == null) {
                        C1HNH.LIZLLL = new C1HNH();
                    }
                }
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("preInit failed [");
            sb3.append(i);
            sb3.append(", ");
            sb3.append(Build.MANUFACTURER);
            sb3.append("]");
            C1HNS.LIZIZ(StringBuilderCache.release(sb3));
        }
        NitaFullInflaterOpt.LIZ = true;
    }
}
