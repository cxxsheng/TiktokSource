package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh;

import X.C0FSC;
import X.C0FSH;
import X.C0FXC;
import X.C1723450uqC;
import X.C394240FRb;
import X.C394300FRh;
import X.C394310FRi;
import X.C397460FbR;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.exview.ImAvatarImageView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AIDetailViewHolder extends C0FSC<C394240FRb> {
    public static final C394310FRi f = C394300FRh.LIZ(R.layout.__res_0x7f0d187b, AFLambdaS360S0000000_8.get$arr$(203));
    public final ImAvatarImageView a;
    public final TextView b;
    public final TextView c;
    public final LinearLayout d;
    public final Map<String, String> e;

    public static Drawable i2(Context context) {
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.im_group_ai_skill_switch_arrow);
        if (drawable == null) {
            return null;
        }
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f2));
        return drawableMutate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIDetailViewHolder(View item) {
        super(item);
        Intrinsics.checkNotNullParameter(item, "item");
        this.a = (ImAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.avatar_iv);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id._5_res_0x7f0a0672);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id._f);
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id._m_res_0x7f0a060d);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "group_ai_manage");
        linkedHashMap.put("enter_method", "click_group_ai_manage_btn");
        this.e = linkedHashMap;
    }

    @Override // X.C0FSC
    public final void h2(C0FSH c0fsh) throws Throwable {
        IMUser.SkillInfo skillInfo;
        List<IMUser.Skill> skills;
        Integer numValueOf;
        C394240FRb data = (C394240FRb) c0fsh;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.LJIIL(10.0f, 3.0f, true);
        ImFrescoHelper.LIZ(this.a, C0FXC.LIZIZ(data.LIZ), "ImFrescoHelper.bindAvatar1");
        this.b.setText(data.LIZ.getNickName());
        this.c.setText(data.LIZ.getSignature());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(data.LIZIZ);
        IMUser.BotExtraInfo botExtraInfo = data.LIZ.getBotExtraInfo();
        if (botExtraInfo != null && (skillInfo = botExtraInfo.getSkillInfo()) != null && (skills = skillInfo.getSkills()) != null) {
            for (IMUser.Skill skill : skills) {
                List<Integer> filteredGroupTypes = skill.getFilteredGroupTypes();
                if (filteredGroupTypes == null || !filteredGroupTypes.contains(Integer.valueOf(IMExtKt.LJIIZILJ(-1, ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII))))) {
                    LinearLayout skillContainer = this.d;
                    Intrinsics.checkNotNullExpressionValue(skillContainer, "skillContainer");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(skillContainer.getContext()), R.layout.__res_0x7f0d187c, skillContainer, false);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
                    if (textView != null) {
                        textView.setText(skill.getTitle());
                    }
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.desc);
                    if (textView2 != null) {
                        textView2.setText(skill.getDesc());
                    }
                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2te_res_0x7f0abb1b);
                    if (skill.getSkillSwitch() != null && data.LIZJ) {
                        Context context = skillContainer.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        IMUser.SkillSwitch skillSwitch = skill.getSkillSwitch();
                        if (skillSwitch != null && (numValueOf = Integer.valueOf(skillSwitch.getType())) != null) {
                            if (numValueOf.intValue() == 1) {
                                j2(context, textView3, data.LIZLLL, conversationLJII, new ALambdaS481S0200000_8(conversationLJII, this, 78));
                            } else if (numValueOf.intValue() == 2) {
                                if (C397460FbR.LIZLLL()) {
                                    if (textView3 != null) {
                                        textView3.setText(context.getString(R.string.__res_0x7f1140a0));
                                        textView3.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, i2(context), (Drawable) null);
                                        ViewExtensionFunctionsKt.onDebounceClick(500L, textView3, new ALambdaS231S0300000_8(context, data, conversationLJII, 26));
                                    }
                                } else if (textView3 != null) {
                                    textView3.setText(context.getString(R.string.__res_0x7f11409f));
                                    textView3.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, i2(context), (Drawable) null);
                                    ViewExtensionFunctionsKt.onDebounceClick(500L, textView3, new ALambdaS231S0300000_8(context, data, conversationLJII, 26));
                                }
                            } else if (numValueOf.intValue() == 4) {
                                j2(context, textView3, data.LJ, conversationLJII, new ALambdaS231S0300000_8(conversationLJII, data, this, 27));
                            } else if (numValueOf.intValue() == 3) {
                                j2(context, textView3, data.LJFF, conversationLJII, new ALambdaS481S0200000_8(conversationLJII, this, 77));
                            }
                        }
                    } else if (textView3 != null) {
                        textView3.setVisibility(4);
                    }
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    skillContainer.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
            }
        }
    }

    public static void j2(final Context context, TextView textView, boolean z, Conversation conversation, final Function1 function1) {
        if (ConversationExtKt.LLILL(conversation)) {
            if (z) {
                if (textView != null) {
                    textView.setText(context.getString(R.string.__res_0x7f1140a0));
                } else {
                    return;
                }
            } else if (textView == null) {
                return;
            } else {
                textView.setText(context.getString(R.string.__res_0x7f11409f));
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, i2(context), (Drawable) null);
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new Function1<View, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIDetailViewHolder$setCommonSwitch$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    View it = view;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Context context2 = context;
                    if ((context2 instanceof FragmentActivity) && context2 != null) {
                        function1.invoke(context2);
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (z) {
            if (textView == null) {
                return;
            } else {
                textView.setVisibility(4);
            }
        } else {
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            textView.setText(context.getString(R.string.__res_0x7f11409f));
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, null);
    }
}
