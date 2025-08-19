package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.groupupgrade;

import X.AbstractC1832320xfn;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.TaskListItem;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.TaskType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class GroupUpgradeItemBlock extends AbstractC1832320xfn<GroupUpgradeItemBlock> {
    public final TaskListItem s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10631t;
    public final Lazy u;
    public final Lazy v;

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final ViewGroup.MarginLayoutParams LJIILIIL() {
        return new ViewGroup.MarginLayoutParams(-1, UExKt.LIZIZ(52));
    }

    public final void LJJIIZ() {
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.v.getValue();
        ViewExtensionsKt.LJIIIIZZ(appCompatImageView);
        appCompatImageView.setImageDrawable(ContextCompat.getDrawable(appCompatImageView.getContext(), R.drawable.im_icon_group_upgrade_task_done));
        float f = 20;
        ViewExtensionKt.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), appCompatImageView);
        appCompatImageView.setPadding(0, 0, 0, 0);
    }

    public final void LJJIIZI() {
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.v.getValue();
        ViewExtensionsKt.LJIIIIZZ(appCompatImageView);
        appCompatImageView.setImageDrawable(ContextCompat.getDrawable(appCompatImageView.getContext(), R.drawable.im_icon_right_more_12));
        ViewExtensionKt.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), appCompatImageView);
        appCompatImageView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJIIJJI() {
        TaskListItem taskListItem = this.s;
        ViewExtensionsKt.makeGone((View) this.u.getValue());
        ViewExtensionsKt.makeGone((View) this.v.getValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), null);
        ((TextView) this.f10631t.getValue()).setText(taskListItem.getTaskName());
        Integer taskType = taskListItem.getTaskType();
        int value = TaskType.VERIFIED.getValue();
        if (taskType != null && taskType.intValue() == value) {
            Integer taskStatus = taskListItem.getTaskStatus();
            if (taskStatus != null && taskStatus.intValue() == 1) {
                LJJIIZ();
            } else {
                LJJIIZI();
                LJJIIJZLJL(this, R.string.__res_0x7f114232, null, 2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS40S0100000_2(taskListItem, 2626));
            }
        } else {
            int value2 = TaskType.SCHEMA_COMMON.getValue();
            if (taskType != null && taskType.intValue() == value2) {
                Integer taskStatus2 = taskListItem.getTaskStatus();
                if (taskStatus2 != null && taskStatus2.intValue() == 1) {
                    LJJIIZ();
                } else {
                    LJJIIZI();
                    LJJIIJZLJL(this, 0, taskListItem.getTaskDesc(), 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS40S0100000_2(taskListItem, 2627));
                }
            } else {
                Integer taskStatus3 = taskListItem.getTaskStatus();
                if (taskStatus3 != null && taskStatus3.intValue() == 1) {
                    LJJIIZ();
                } else {
                    LJJIIJZLJL(this, 0, taskListItem.getTaskDesc(), 1);
                }
            }
        }
        Context context = LJJI();
        Intrinsics.checkNotNullParameter(context, "context");
        LJJIFFI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060114));
    }

    public GroupUpgradeItemBlock(TaskListItem data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.s = data;
        this.f10631t = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 349));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 347));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 348));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d164e, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static void LJJIIJZLJL(GroupUpgradeItemBlock groupUpgradeItemBlock, int i, String str, int i2) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        groupUpgradeItemBlock.getClass();
        if (i != 0) {
            ViewExtensionsKt.LJIIIIZZ((View) groupUpgradeItemBlock.u.getValue());
            ((TextView) groupUpgradeItemBlock.u.getValue()).setText(i);
        }
        if (str != null && str.length() != 0) {
            ViewExtensionsKt.LJIIIIZZ((View) groupUpgradeItemBlock.u.getValue());
            ((TextView) groupUpgradeItemBlock.u.getValue()).setText(str);
        }
    }
}
