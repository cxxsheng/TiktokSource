package com.ss.android.ugc.aweme.im.format.rips.personalcard;

import X.C05I4;
import X.C1709400uTX;
import X.C1711350uWg;
import X.C1752906my;
import X.C1866710yZG;
import X.C571770MNw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import X.InterfaceC1702450uIK;
import Y.ACListenerS3S1101000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatPersonalCardCellUI extends AbsCellUI<FormatPersonalCardState> implements InterfaceC1702450uIK {
    public AvatarImageView avatar;
    public TextView description;
    public final List<Integer> ids = new ArrayList();
    public boolean isLogged;
    public TextView nickName;
    public RelativeLayout tagContainer;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardCellUI.bindTag()");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.jgu;
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.uwt, false, false, 6);
    }

    private final void setTagContainerLayout() {
        Object layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int iLIZ = (int) C1752906my.LIZ(getItemView().getContext(), 8.0f);
        Iterator<T> it = this.ids.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            int iIntValue = ((Number) it.next()).intValue();
            RelativeLayout relativeLayout = this.tagContainer;
            RelativeLayout.LayoutParams layoutParams2 = null;
            if (relativeLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, iIntValue)) != null) {
                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            }
            if (i % 2 == 0) {
                if (layoutParams2 != null) {
                    layoutParams2.addRule(20);
                }
                if (i >= 2 && layoutParams2 != null) {
                    layoutParams2.addRule(3, this.ids.get(i - 2).intValue());
                    layoutParams2.topMargin = iLIZ;
                }
            } else {
                if (layoutParams2 != null) {
                    layoutParams2.addRule(17, this.ids.get(i - 1).intValue());
                    layoutParams2.setMarginStart(iLIZ);
                }
                if (i >= 2 && layoutParams2 != null) {
                    layoutParams2.addRule(3, this.ids.get(i - 2).intValue());
                    layoutParams2.topMargin = iLIZ;
                }
            }
            RelativeLayout relativeLayout2 = this.tagContainer;
            if (relativeLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout2, iIntValue)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
            }
            i = i2;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.avatar = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.avatar);
        this.nickName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.w0m);
        this.description = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._2h4_res_0x7f0ab94f);
        this.tagContainer = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.u6z);
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.jgu).setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d124b, itemView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void mobPersonalCardShow(FormatPlayServiceLogic formatPlayServiceLogic, Message message) {
        String value;
        String value2;
        String value3;
        Long value4;
        Long value5;
        String strLJIIIZ;
        C1711350uWg c1711350uWg;
        InterfaceC1162204Zt<String> interfaceC1162204ZtZk1;
        String value6;
        C1711350uWg c1711350uWg2;
        InterfaceC1702306eo<Long> interfaceC1702306eoJl1;
        C1711350uWg c1711350uWg3;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtIl1;
        C1711350uWg c1711350uWg4;
        InterfaceC1702306eo<String> interfaceC1702306eoAl1;
        C1711350uWg c1711350uWg5;
        InterfaceC1702306eo<String> interfaceC1702306eoGl1;
        C1711350uWg c1711350uWg6;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "";
        if (formatPlayServiceLogic == null || (c1711350uWg6 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoFl1 = c1711350uWg6.fl1()) == null || (value = interfaceC1702306eoFl1.getValue()) == null) {
            value = "";
        }
        linkedHashMap.put("enter_from", value);
        if (formatPlayServiceLogic == null || (c1711350uWg5 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoGl1 = c1711350uWg5.gl1()) == null || (value2 = interfaceC1702306eoGl1.getValue()) == null) {
            value2 = "";
        }
        linkedHashMap.put("enter_method", value2);
        if (formatPlayServiceLogic == null || (c1711350uWg4 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoAl1 = c1711350uWg4.al1()) == null || (value3 = interfaceC1702306eoAl1.getValue()) == null) {
            value3 = "";
        }
        linkedHashMap.put("format_digital_human_id", value3);
        Long lValueOf = null;
        if (formatPlayServiceLogic != null && (c1711350uWg3 = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtIl1 = c1711350uWg3.il1()) != null) {
            value4 = interfaceC1162204ZtIl1.getValue();
        } else {
            value4 = null;
        }
        linkedHashMap.put("format_id", String.valueOf(value4));
        if (formatPlayServiceLogic != null && (c1711350uWg2 = formatPlayServiceLogic.e) != null && (interfaceC1702306eoJl1 = c1711350uWg2.jl1()) != null) {
            value5 = interfaceC1702306eoJl1.getValue();
        } else {
            value5 = null;
        }
        linkedHashMap.put("format_owner_id", String.valueOf(value5));
        if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtZk1 = c1711350uWg.Zk1()) != null && (value6 = interfaceC1162204ZtZk1.getValue()) != null) {
            str = value6;
        }
        linkedHashMap.put("action_type", str);
        if (message != null) {
            strLJIIIZ = C1709400uTX.LJIIIZ(message);
        } else {
            strLJIIIZ = null;
        }
        linkedHashMap.put("req_id", String.valueOf(strLJIIIZ));
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        }
        linkedHashMap.put("message_id", String.valueOf(lValueOf));
        C1866710yZG.LJFF("format_persona_show", linkedHashMap);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((FormatPersonalCardState) c05i4, i, (List<? extends Object>) list);
    }

    private final void bindTag(String str, int i, FormatPersonalCardState formatPersonalCardState) {
        GradientDrawable gradientDrawable;
        Drawable drawableMutate = null;
        View viewInflate = LayoutInflater.from(getItemView().getContext()).inflate(R.layout.__res_0x7f0d124e, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kfk);
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            Drawable background = viewInflate.getBackground();
            if (background != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setColor(ABIMExperienceOptPart1.LIZIZ());
                viewInflate.setBackground(gradientDrawable);
            }
        }
        android_view_View_fork_by_sceneContext_setId(viewInflate, View.generateViewId());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new LinearLayout.LayoutParams(-2, (int) C1752906my.LIZ(getItemView().getContext(), 34.0f)));
        textView.setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS3S1101000_2(formatPersonalCardState, i, str, 3));
        RelativeLayout relativeLayout = this.tagContainer;
        if (relativeLayout != null) {
            relativeLayout.addView(viewInflate);
        }
        this.ids.add(Integer.valueOf(viewInflate.getId()));
    }

    public void onBindState(FormatPersonalCardState state, int i, List<? extends Object> payloads) {
        Message messageLJJIL;
        Message messageLJJIL2;
        RelativeLayout relativeLayout;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        RelativeLayout relativeLayout2 = this.tagContainer;
        if (relativeLayout2 != null) {
            if (relativeLayout2.getChildCount() > 0 && (relativeLayout = this.tagContainer) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(relativeLayout);
            }
            this.ids.clear();
        }
        ImFrescoHelper.LIZ(this.avatar, state.getAvatar(), "ImFrescoHelper.bindAvatar1");
        TextView textView = this.nickName;
        if (textView != null) {
            textView.setText(state.getNickName());
        }
        TextView textView2 = this.description;
        if (textView2 != null) {
            textView2.setText(state.getDescription());
        }
        List<String> tags = state.getTags();
        int i2 = 0;
        if (tags != null) {
            int i3 = 0;
            for (Object obj : tags) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                bindTag((String) obj, i3, state);
                i3 = i4;
            }
        }
        setTagContainerLayout();
        if (!this.isLogged) {
            FormatPlayServiceLogic playServiceLogic = state.getPlayServiceLogic();
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null) {
                messageLJJIL = cellInteractLIZ.LJJIL();
            } else {
                messageLJJIL = null;
            }
            mobPersonalCardShow(playServiceLogic, messageLJJIL);
            List<String> tags2 = state.getTags();
            if (tags2 != null) {
                for (Object obj2 : tags2) {
                    int i5 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) obj2;
                    FormatPlayServiceLogic playServiceLogic2 = state.getPlayServiceLogic();
                    if (str == null) {
                        str = "";
                    }
                    int i6 = (i2 / 2) + 1;
                    int i7 = (i2 % 2) + 1;
                    CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
                    if (cellInteractLIZ2 != null) {
                        messageLJJIL2 = cellInteractLIZ2.LJJIL();
                    } else {
                        messageLJJIL2 = null;
                    }
                    mobPersonalTagsShow(playServiceLogic2, str, i6, i7, messageLJJIL2);
                    i2 = i5;
                }
            }
            this.isLogged = true;
        }
    }

    private final void mobPersonalTagsShow(FormatPlayServiceLogic formatPlayServiceLogic, String str, int i, int i2, Message message) {
        String value;
        String value2;
        String value3;
        Long value4;
        Long value5;
        String strLJIIIZ;
        C1711350uWg c1711350uWg;
        InterfaceC1162204Zt<String> interfaceC1162204ZtZk1;
        String value6;
        C1711350uWg c1711350uWg2;
        InterfaceC1702306eo<Long> interfaceC1702306eoJl1;
        C1711350uWg c1711350uWg3;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtIl1;
        C1711350uWg c1711350uWg4;
        InterfaceC1702306eo<String> interfaceC1702306eoAl1;
        C1711350uWg c1711350uWg5;
        InterfaceC1702306eo<String> interfaceC1702306eoGl1;
        C1711350uWg c1711350uWg6;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = "";
        if (formatPlayServiceLogic == null || (c1711350uWg6 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoFl1 = c1711350uWg6.fl1()) == null || (value = interfaceC1702306eoFl1.getValue()) == null) {
            value = "";
        }
        linkedHashMap.put("enter_from", value);
        if (formatPlayServiceLogic == null || (c1711350uWg5 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoGl1 = c1711350uWg5.gl1()) == null || (value2 = interfaceC1702306eoGl1.getValue()) == null) {
            value2 = "";
        }
        linkedHashMap.put("enter_method", value2);
        if (formatPlayServiceLogic == null || (c1711350uWg4 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoAl1 = c1711350uWg4.al1()) == null || (value3 = interfaceC1702306eoAl1.getValue()) == null) {
            value3 = "";
        }
        linkedHashMap.put("format_digital_human_id", value3);
        Long lValueOf = null;
        if (formatPlayServiceLogic != null && (c1711350uWg3 = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtIl1 = c1711350uWg3.il1()) != null) {
            value4 = interfaceC1162204ZtIl1.getValue();
        } else {
            value4 = null;
        }
        linkedHashMap.put("format_id", String.valueOf(value4));
        if (formatPlayServiceLogic != null && (c1711350uWg2 = formatPlayServiceLogic.e) != null && (interfaceC1702306eoJl1 = c1711350uWg2.jl1()) != null) {
            value5 = interfaceC1702306eoJl1.getValue();
        } else {
            value5 = null;
        }
        linkedHashMap.put("format_owner_id", String.valueOf(value5));
        if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtZk1 = c1711350uWg.Zk1()) != null && (value6 = interfaceC1162204ZtZk1.getValue()) != null) {
            str2 = value6;
        }
        linkedHashMap.put("action_type", str2);
        linkedHashMap.put("persona_button_content", str);
        linkedHashMap.put("persona_button_row", String.valueOf(i));
        linkedHashMap.put("persona_button_column", String.valueOf(i2));
        if (message != null) {
            strLJIIIZ = C1709400uTX.LJIIIZ(message);
        } else {
            strLJIIIZ = null;
        }
        linkedHashMap.put("req_id", String.valueOf(strLJIIIZ));
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        }
        linkedHashMap.put("message_id", String.valueOf(lValueOf));
        C1866710yZG.LJFF("format_persona_button_show", linkedHashMap);
    }
}
