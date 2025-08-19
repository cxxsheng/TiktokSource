package com.ss.android.ugc.aweme.profile.panda;

import X.C10SN;
import X.C19348710g6;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.panda.PandaTabLayout$initView$2$8", f = "PandaTabLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class PandaTabLayout$initView$2$8 extends SuspendLambda implements Function3<Integer, Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ int I$0;
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ PandaTabLayout this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PandaTabLayout$initView$2$8(PandaTabLayout pandaTabLayout, Continuation<? super PandaTabLayout$initView$2$8> continuation) {
        super(3, continuation);
        this.this$0 = pandaTabLayout;
    }

    public final Object invoke(int i, boolean z, Continuation<? super Unit> continuation) {
        PandaTabLayout$initView$2$8 pandaTabLayout$initView$2$8 = new PandaTabLayout$initView$2$8(this.this$0, continuation);
        pandaTabLayout$initView$2$8.I$0 = i;
        pandaTabLayout$initView$2$8.Z$0 = z;
        return pandaTabLayout$initView$2$8.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(num.intValue(), bool.booleanValue(), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iCl1;
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int i = this.I$0;
            boolean z = this.Z$0;
            final PandaTabLayout pandaTabLayout = this.this$0;
            FragmentActivity fragmentActivityLJJIJIIJI = pandaTabLayout.LJJIJIIJI();
            if (fragmentActivityLJJIJIIJI != null) {
                if (pandaTabLayout.p == null) {
                    pandaTabLayout.p = Keva.getRepo("keva_repo_profile_component");
                }
                ProfileTabViewModel profileTabViewModel = pandaTabLayout.j;
                if (profileTabViewModel != null) {
                    iCl1 = profileTabViewModel.cl1(i);
                } else {
                    iCl1 = -1;
                }
                final C10SN c10snLJLJJLL = pandaTabLayout.LJLJJLL(iCl1);
                if (c10snLJLJJLL != 0 && z) {
                    HashMap map = new HashMap();
                    map.put("enter_from", "others_homepage");
                    C19348710g6 c19348710g6LJJJJLL = pandaTabLayout.LJJJJLL();
                    if (c19348710g6LJJJJLL != null) {
                        str = c19348710g6LJJJJLL.LJJIIZI;
                    } else {
                        str = null;
                    }
                    map.put("to_user_id", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("output_fast_return_show", map, "com.ss.android.ugc.aweme.profile.panda.PandaTabLayout", "com.ss.android.ugc.aweme.profile.panda.PandaTabLayout", "handleQuickToTopShow", "(IZ)V", "0");
                    Keva keva = pandaTabLayout.p;
                    Intrinsics.checkNotNull(keva);
                    if (!keva.getBoolean("profile_quick_to_top_bubble_showed", false) && i != 14) {
                        DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLJJIJIIJI);
                        builder.setBgColor(-449234108);
                        String string = fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f117038);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        builder.setBubbleText(string);
                        builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                        builder.setYOffset(-((int) UIUtils.dip2Px(fragmentActivityLJJIJIIJI, 7.0f)));
                        builder.setOutSideTouchable(false);
                        pandaTabLayout.l = builder.build();
                        TimonTransmit.android_view_View_postDelayed((View) c10snLJLJJLL, new Runnable() { // from class: X.10MV
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String str2;
                                DuxPopover duxPopover = pandaTabLayout.l;
                                if (duxPopover != null) {
                                    Intrinsics.checkNotNull(duxPopover);
                                    duxPopover.show(c10snLJLJJLL.getQuickToTopView(), 48, true);
                                }
                                Keva keva2 = pandaTabLayout.p;
                                Intrinsics.checkNotNull(keva2);
                                keva2.storeBoolean("profile_quick_to_top_bubble_showed", true);
                                HashMap map2 = new HashMap();
                                map2.put("enter_from", "others_homepage");
                                C19348710g6 c19348710g6LJJJJLL2 = pandaTabLayout.LJJJJLL();
                                if (c19348710g6LJJJJLL2 != null) {
                                    str2 = c19348710g6LJJJJLL2.LJJIIZI;
                                } else {
                                    str2 = null;
                                }
                                map2.put("to_user_id", str2);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("output_fast_return_bubble_show", map2, "com.ss.android.ugc.aweme.profile.panda.PandaTabLayout", "com.ss.android.ugc.aweme.profile.panda.PandaTabLayout$handleQuickToTopShow$1", "run", "()V", "0");
                            }
                        }, 300L);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
