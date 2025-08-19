package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C06SA;
import X.C0FEA;
import X.C0FF8;
import X.C0FQE;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1831510xeU;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20848916bU;
import X.C2294691El6;
import X.C393800FPj;
import X.C397250Fb6;
import X.C398280Fcl;
import X.C559630LqQ;
import X.C574510MYk;
import X.InterfaceC1834850xjs;
import X.InterfaceC1847080y3b;
import X.InterfaceC2294701El7;
import Y.ACListenerS21S0200000_8;
import Y.ATListenerS647S0100000_42;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.im.infra.view.SmartAvatarBorderView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMBlueLinkExp;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAnnouncementFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.api.LiveAdvancedNoticeApi;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.SubscribeInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.WebcastAnnouncementInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonLinkCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveAdvancedNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.SelectableTextViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import com.ss.android.ugc.aweme.im.sdk.group.model.GroupAnnouncementExtra;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import defpackage.v2;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class GroupAnnouncementFragment extends IMBaseFragment implements InterfaceC2294701El7 {
    public final Lazy A;
    public final Lazy B;
    public int C;
    public String D;
    public String E;
    public String F;
    public int G;
    public WebcastAnnouncementInfo H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10611J;
    public boolean K;
    public String L;
    public Map<Integer, View> g;
    public final Lazy h;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10612m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10613t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public TextSelectHelper x;
    public boolean y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final String getFragmentTag() {
        return "GroupAnnouncementFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1813;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/ui/GroupAnnouncementFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GroupAnnouncementFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int uV(int i) {
        return 0;
    }

    public final String getConversationId() {
        return this.D;
    }

    public GroupAnnouncementFragment() {
        this(null, null);
    }

    public final ConstraintLayout AV() {
        return (ConstraintLayout) this.r.getValue();
    }

    public final RichTextSpanInterceptNoTextView BV() {
        return (RichTextSpanInterceptNoTextView) this.f10613t.getValue();
    }

    public final ImTextTitleBar getTitleBar() {
        return (ImTextTitleBar) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    public final TextView zV() {
        return (TextView) this.o.getValue();
    }

    @Override // X.InterfaceC2294701El7
    public final C2294691El6 getPositionLimit() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(getTitleBar(), iArr);
        return new C2294691El6(iArr[1] + UnitUtils.dp2px(44.0d), UserPublishActiveness.INVALID_VALUE);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initParams() {
        String string;
        int i;
        int i2;
        String string2;
        String string3;
        String string4;
        Bundle arguments = getArguments();
        String str = null;
        if (arguments != null) {
            string = arguments.getString("conversation_id");
        } else {
            string = null;
        }
        this.D = string;
        Bundle arguments2 = getArguments();
        boolean z = false;
        if (arguments2 != null) {
            i = arguments2.getInt("parent_height", 0);
        } else {
            i = 0;
        }
        this.G = i;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            i2 = arguments3.getInt("parentId");
        } else {
            i2 = 0;
        }
        this.C = i2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string2 = arguments4.getString("source");
        } else {
            string2 = null;
        }
        this.E = string2;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            string3 = arguments5.getString("enter_from");
        } else {
            string3 = null;
        }
        this.L = string3;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            string4 = arguments6.getString("live_announce_info");
        } else {
            string4 = null;
        }
        try {
            this.H = (WebcastAnnouncementInfo) GsonUtil.LJ(WebcastAnnouncementInfo.class, string4);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.gro5", "inp", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            IMLog.e(th);
        }
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            z = arguments7.getBoolean("is_live_announce");
        }
        this.I = z;
        String strLIZ = C0FQE.LIZ();
        if (strLIZ != null) {
            str = strLIZ;
        }
        this.F = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public void initView() {
        int i;
        String str = this.D;
        if (str == null || this.F == null) {
            return;
        }
        Intrinsics.checkNotNull(str);
        String str2 = this.F;
        Intrinsics.checkNotNull(str2);
        HV(Integer.valueOf(C397250Fb6.LIZIZ(str, str2)));
        ImTextTitleBar titleBar = getTitleBar();
        if (this.I) {
            i = R.string.__res_0x7f1143bd;
        } else {
            i = R.string.__res_0x7f111206;
        }
        titleBar.setTitle(i);
        getTitleBar().setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xjy
            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                C06SA c06sa = this.LIZ.c;
                if (c06sa != null) {
                    c06sa.x(-1, null);
                }
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                FragmentManager supportFragmentManager;
                FragmentTransaction fragmentTransactionBeginTransaction;
                if (this.LIZ.I) {
                    return;
                }
                final GroupAnnouncementFragment groupAnnouncementFragment = this.LIZ;
                String string = null;
                GroupInfoEditFragment groupInfoEditFragment = new GroupInfoEditFragment(new C06SA() { // from class: X.0xjz
                    @Override // X.C06SA
                    public final void x(int i2, Object obj) {
                        FragmentActivity activity = groupAnnouncementFragment.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                    }
                }, null);
                GroupAnnouncementFragment groupAnnouncementFragment2 = this.LIZ;
                Bundle bundle = new Bundle();
                CharSequence text = groupAnnouncementFragment2.BV().getText();
                if (text != null) {
                    string = text.toString();
                }
                bundle.putString("editInfo", string);
                bundle.putString("conversation_id", groupAnnouncementFragment2.getConversationId());
                bundle.putString("source", groupAnnouncementFragment2.E);
                String str3 = groupAnnouncementFragment2.L;
                if (str3 == null) {
                    str3 = "setting";
                }
                bundle.putString("enter_from", str3);
                bundle.putInt("type", 1);
                groupInfoEditFragment.setArguments(bundle);
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.hide(this.LIZ);
                    fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f0101b7, 0, 0, R.anim.__res_0x7f0101b8);
                    fragmentTransactionBeginTransaction.replace(this.LIZ.C, groupInfoEditFragment, "GroupAnnouncementFragment");
                    fragmentTransactionBeginTransaction.addToBackStack("GroupAnnouncementFragment");
                    fragmentTransactionBeginTransaction.commit();
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener((View) this.z.getValue(), new ATListenerS647S0100000_42(this, 6));
        View view = (View) this.u.getValue();
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS647S0100000_42(this, 7));
        }
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextViewBV = BV();
        if (richTextSpanInterceptNoTextViewBV != null) {
            richTextSpanInterceptNoTextViewBV.setTextSize(15.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener((View) this.u.getValue(), new View.OnLongClickListener() { // from class: X.16by
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view2);
                }
                OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC20851916by.class.getName());
                return LIZ(this, view2);
            }

            public static boolean LIZ(ViewOnLongClickListenerC20851916by viewOnLongClickListenerC20851916by, View view2) {
                String simpleName;
                String string = null;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC20851916by.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupAnnouncementFragment$initView$6", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupAnnouncementFragment$initView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                GroupAnnouncementFragment groupAnnouncementFragment = viewOnLongClickListenerC20851916by.a;
                if (groupAnnouncementFragment.x == null && !groupAnnouncementFragment.y) {
                    RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextViewBV2 = groupAnnouncementFragment.BV();
                    if (richTextSpanInterceptNoTextViewBV2 != null) {
                        GroupAnnouncementFragment groupAnnouncementFragment2 = viewOnLongClickListenerC20851916by.a;
                        TextSelectHelper.Builder builder = new TextSelectHelper.Builder(richTextSpanInterceptNoTextViewBV2);
                        builder.setCursorHandleSize(UnitUtils.dp2px(15.0d));
                        builder.setCursorHandleColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(richTextSpanInterceptNoTextViewBV2.getContext(), R.color.__res_0x7f061101));
                        builder.setSelectedColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(richTextSpanInterceptNoTextViewBV2.getContext(), R.color.__res_0x7f060f38));
                        groupAnnouncementFragment2.x = builder.apply();
                    }
                    final GroupAnnouncementFragment groupAnnouncementFragment3 = viewOnLongClickListenerC20851916by.a;
                    TextSelectHelper textSelectHelper = groupAnnouncementFragment3.x;
                    if (textSelectHelper != null) {
                        textSelectHelper.setSelectListener(new TextSelectHelper.OnSelectListener() { // from class: X.16c1
                            @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper.OnSelectListener
                            public final void onSelectCancel() {
                                ((SelectableTextViewModel) groupAnnouncementFragment3.f10611J.getValue()).hideSelection();
                            }

                            @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper.OnSelectListener
                            public final void onTextSelected(TextSelectHelper.SelectedTextInfo selectedTextInfo, int i2, int i3) {
                                Intrinsics.checkNotNullParameter(selectedTextInfo, "selectedTextInfo");
                                groupAnnouncementFragment3.FV(i2, selectedTextInfo.subSequence.toString(), true);
                            }
                        });
                    }
                    RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextViewBV3 = viewOnLongClickListenerC20851916by.a.BV();
                    TextSelectHelper textSelectHelper2 = viewOnLongClickListenerC20851916by.a.x;
                    if (richTextSpanInterceptNoTextViewBV3.d == null) {
                        richTextSpanInterceptNoTextViewBV3.d = new C2234771CSa(richTextSpanInterceptNoTextViewBV3, textSelectHelper2);
                    }
                }
                GroupAnnouncementFragment groupAnnouncementFragment4 = viewOnLongClickListenerC20851916by.a;
                TextSelectHelper textSelectHelper3 = groupAnnouncementFragment4.x;
                if (textSelectHelper3 != null) {
                    textSelectHelper3.LJIIJJI = groupAnnouncementFragment4;
                    textSelectHelper3.show();
                }
                GroupAnnouncementFragment groupAnnouncementFragment5 = viewOnLongClickListenerC20851916by.a;
                CharSequence text = groupAnnouncementFragment5.BV().getText();
                if (text != null) {
                    string = text.toString();
                }
                groupAnnouncementFragment5.FV(0, string, false);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        ((SelectableTextViewModel) this.f10611J.getValue()).getHideSelectionLiveData().observe(this, new C393800FPj(new ALambdaS926S0100000_42(this, 254)));
        ((SelectableTextViewModel) this.f10611J.getValue()).b.observe(this, new C393800FPj(new ALambdaS926S0100000_42(this, 255)));
        if (ImSafeGroupBigFontSetting.LIZ()) {
            C398280Fcl.LIZ(getTitleBar());
            IMViewExtKt.LIZLLL((View) this.v.getValue(), UExKt.LIZIZ(16), UExKt.LIZIZ(16), UExKt.LIZIZ(16), UExKt.LIZIZ(24));
            ((View) this.w.getValue()).setPadding(0, UExKt.LIZIZ(10), 0, UExKt.LIZIZ(8));
            BV().setPadding(0, UExKt.LIZIZ(12), 0, UExKt.LIZIZ(16));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        String strRelease;
        ConversationCoreInfo coreInfo;
        Pair pair;
        String strValueOf;
        ConversationCoreInfo coreInfo2;
        String string;
        Member member;
        ConversationCoreInfo coreInfo3;
        super.onResume();
        Integer numValueOf = null;
        if (this.I) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.D);
            C0FF8 c0ff8 = new C0FF8();
            if (conversationLJII != null && (coreInfo3 = conversationLJII.getCoreInfo()) != null) {
                string = Long.valueOf(coreInfo3.getOwner()).toString();
            } else {
                string = null;
            }
            c0ff8.LIZ.LIZ = string;
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "GroupAnnouncementDialog-initLiveAnnouncementView";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS926S0100000_42(this, 257));
            if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
                numValueOf = Integer.valueOf(member.getRole());
            }
            int value = GroupRole.OWNER.getValue();
            if (numValueOf == null || numValueOf.intValue() != value) {
                ((View) this.n.getValue()).setVisibility(0);
            }
            zV().setVisibility(0);
            GV(this.H);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.n.getValue(), new ACListenerS21S0200000_8(conversationLJII, this, 24));
            return;
        }
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.D);
        StringBuilder sb = new StringBuilder("GroupAnnouncementFragment updateAnnouncement: ");
        if (conversationLJII2 != null && (coreInfo2 = conversationLJII2.getCoreInfo()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(coreInfo2.getExt().get("a:s_notice"));
            sb2.append(", ");
            sb2.append(coreInfo2.getNotice());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = null;
        }
        sb.append(strRelease);
        CrashlyticsWrapper.log(sb.toString());
        if (conversationLJII2 == null || (coreInfo = conversationLJII2.getCoreInfo()) == null) {
            return;
        }
        CommonLinkCardContent commonLinkCardContentLJJIZ = ConversationExtKt.LJJIZ(conversationLJII2);
        if (IMBlueLinkExp.LIZ()) {
            pair = TuplesKt.to(Integer.valueOf(R.color.__res_0x7f060f02), Boolean.FALSE);
        } else {
            pair = TuplesKt.to(Integer.valueOf(R.color.TextPrimary), Boolean.TRUE);
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
        if (commonLinkCardContentLJJIZ != null) {
            C574510MYk.LIZ(BV(), commonLinkCardContentLJJIZ, null, zBooleanValue, iIntValue);
        } else {
            BV().setText(C20848916bU.LJIIJ(new TextView(getContext()), coreInfo.getNotice(), coreInfo.getConversationId(), iIntValue, zBooleanValue));
            BV().requestLayout();
        }
        String str = coreInfo.getExt().get("a:s_notice");
        if (str != null) {
            try {
                GroupAnnouncementExtra groupAnnouncementExtra = (GroupAnnouncementExtra) GsonUtil.LJ(GroupAnnouncementExtra.class, str);
                if (groupAnnouncementExtra != null && groupAnnouncementExtra.isValid()) {
                    String strValueOf2 = String.valueOf(groupAnnouncementExtra.getUpdateTime());
                    if (strValueOf2 != null) {
                        try {
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTimeInMillis(Long.parseLong(strValueOf2) * 1000);
                            DmtTextView dmtTextView = (DmtTextView) this.f10612m.getValue();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(calendar.get(1));
                            sb3.append((char) 24180);
                            sb3.append(calendar.get(2) + 1);
                            sb3.append((char) 26376);
                            sb3.append(calendar.get(5));
                            sb3.append("日 ");
                            sb3.append(calendar.get(11));
                            sb3.append(':');
                            int i = calendar.get(12);
                            if (i < 10) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append('0');
                                sb4.append(i);
                                strValueOf = StringBuilderCache.release(sb4);
                            } else {
                                strValueOf = String.valueOf(i);
                            }
                            sb3.append(strValueOf);
                            dmtTextView.setText(StringBuilderCache.release(sb3));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.gro5", "uti", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.logException(e);
                        }
                    }
                    C0FF8 c0ff82 = new C0FF8();
                    c0ff82.LIZ.LIZ = groupAnnouncementExtra.getUpdateUserId();
                    UserRequestParam userRequestParam2 = c0ff82.LIZ;
                    userRequestParam2.LJ = "updateAnnouncement";
                    IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS926S0100000_42(this, 256));
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.gro5", "ugrann2", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
            }
            IV(null, true);
            return;
        }
        IV(null, true);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.g).get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void CV(String str) {
        long owner;
        String str2;
        Long announcementId;
        SubscribeInfo subscribeInfo;
        Integer subscribeStatus;
        ConversationCoreInfo coreInfo;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.D);
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            owner = coreInfo.getOwner();
        } else {
            owner = 0;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        String str3 = "0";
        if (!TextUtils.equals(platformAbility.getAccount().getCurUserId(), String.valueOf(owner))) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        WebcastAnnouncementInfo webcastAnnouncementInfo = this.H;
        if (webcastAnnouncementInfo != null && (subscribeInfo = webcastAnnouncementInfo.getSubscribeInfo()) != null && (subscribeStatus = subscribeInfo.getSubscribeStatus()) != null && subscribeStatus.intValue() == 0) {
            str3 = ProfileManager.VERSION;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("anchor_id", String.valueOf(owner));
        c1849320y7D.LJJIFFI("enter_from_merge", "chat");
        c1849320y7D.LJJIFFI("enter_method", "fans_group");
        WebcastAnnouncementInfo webcastAnnouncementInfo2 = this.H;
        if (webcastAnnouncementInfo2 != null) {
            announcementId = webcastAnnouncementInfo2.getAnnouncementId();
        } else {
            announcementId = null;
        }
        c1849320y7D.LJI(announcementId, "appointment_id");
        c1849320y7D.LJJIFFI("push_open_type", platformAbility.getLive().LJIIIIZZ());
        c1849320y7D.LJJIFFI("is_anchor", str2);
        c1849320y7D.LJJIFFI("is_able_click", str3);
        try {
            c1849320y7D.LJJIFFI("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("event_author_id", owner)))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.gro5", "mlivann1care", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    public final void EV(final boolean z) throws NumberFormatException {
        String str;
        Long lValueOf;
        long jLongValue;
        long j;
        WebcastAnnouncementInfo webcastAnnouncementInfo;
        Long announcementId;
        ConversationCoreInfo coreInfo;
        if (z) {
            str = "reserve";
        } else {
            str = "cancel";
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.D);
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            lValueOf = Long.valueOf(coreInfo.getOwner());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        String str2 = this.D;
        if (str2 == null) {
            str2 = "";
        }
        C1848800y6N.LJJI(strValueOf, str2, ConversationExtKt.LJJJLZIJ(conversationLJII), "live_notice", str);
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.D);
        if (conversationLJII2 == null) {
            return;
        }
        LiveAdvancedNoticeApi.LIZ.getClass();
        long msgId = 0;
        if (LiveAdvancedNoticeApi.Companion.LIZIZ() && (webcastAnnouncementInfo = this.H) != null && (announcementId = webcastAnnouncementInfo.getAnnouncementId()) != null) {
            jLongValue = announcementId.longValue();
        } else {
            jLongValue = 0;
        }
        LiveAdvancedNoticeApi liveAdvancedNoticeApiLIZ = LiveAdvancedNoticeApi.Companion.LIZ();
        String str3 = this.D;
        if (str3 != null) {
            j = Long.parseLong(str3);
        } else {
            j = 0;
        }
        WebcastAnnouncementInfo webcastAnnouncementInfo2 = this.H;
        if (webcastAnnouncementInfo2 != null) {
            msgId = webcastAnnouncementInfo2.getMsgId();
        }
        C1831510xeU.LIZJ(liveAdvancedNoticeApiLIZ.subscribeLive(j, z ? 1 : 0, msgId, conversationLJII2.getConversationShortId(), jLongValue), new ApiObserver<BaseResponse>() { // from class: X.16bt
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114529), 0, 12);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestSubscribeLiving onError:");
                sb.append(e);
                IMLog.i(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(BaseResponse baseResponse) {
                String strLIZ;
                Unit unit;
                int iIntValue;
                Integer subscribeCount;
                int iIntValue2;
                Integer subscribeCount2;
                BaseResponse baseResponse2 = baseResponse;
                if (baseResponse2 != null && baseResponse2.status_code == 0 && 1 != 0) {
                    boolean z2 = z;
                    GroupAnnouncementFragment groupAnnouncementFragment = this;
                    if (z2) {
                        C1745020vOz.LJII(groupAnnouncementFragment.getContext(), R.string.__res_0x7f1143ed, 0, 12);
                        WebcastAnnouncementInfo webcastAnnouncementInfo3 = groupAnnouncementFragment.H;
                        if (webcastAnnouncementInfo3 != null) {
                            SubscribeInfo subscribeInfo = webcastAnnouncementInfo3.getSubscribeInfo();
                            if (subscribeInfo != null) {
                                subscribeInfo.setSubscribeStatus(1);
                            }
                            SubscribeInfo subscribeInfo2 = webcastAnnouncementInfo3.getSubscribeInfo();
                            if (subscribeInfo2 != null) {
                                SubscribeInfo subscribeInfo3 = webcastAnnouncementInfo3.getSubscribeInfo();
                                if (subscribeInfo3 != null && (subscribeCount2 = subscribeInfo3.getSubscribeCount()) != null) {
                                    iIntValue2 = subscribeCount2.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                subscribeInfo2.setSubscribeCount(Integer.valueOf(iIntValue2 + 1));
                            }
                            C20847116bC.LIZJ(webcastAnnouncementInfo3.getSubscribeInfo());
                            groupAnnouncementFragment.GV(webcastAnnouncementInfo3);
                        }
                        groupAnnouncementFragment.CV("livesdk_live_announce_card_click_success");
                        unit = Unit.INSTANCE;
                    } else {
                        WebcastAnnouncementInfo webcastAnnouncementInfo4 = groupAnnouncementFragment.H;
                        if (webcastAnnouncementInfo4 != null) {
                            SubscribeInfo subscribeInfo4 = webcastAnnouncementInfo4.getSubscribeInfo();
                            if (subscribeInfo4 != null) {
                                subscribeInfo4.setSubscribeStatus(0);
                            }
                            SubscribeInfo subscribeInfo5 = webcastAnnouncementInfo4.getSubscribeInfo();
                            if (subscribeInfo5 != null) {
                                SubscribeInfo subscribeInfo6 = webcastAnnouncementInfo4.getSubscribeInfo();
                                if (subscribeInfo6 != null && (subscribeCount = subscribeInfo6.getSubscribeCount()) != null) {
                                    iIntValue = subscribeCount.intValue();
                                } else {
                                    iIntValue = 1;
                                }
                                subscribeInfo5.setSubscribeCount(Integer.valueOf(iIntValue - 1));
                            }
                            C20847116bC.LIZIZ(webcastAnnouncementInfo4.getSubscribeInfo());
                            groupAnnouncementFragment.GV(webcastAnnouncementInfo4);
                            unit = Unit.INSTANCE;
                        }
                    }
                    if (unit != null) {
                        return;
                    }
                }
                GroupAnnouncementFragment groupAnnouncementFragment2 = this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestSubscribeLiving:");
                sb.append(baseResponse2);
                IMLog.i(StringBuilderCache.release(sb));
                Context context = groupAnnouncementFragment2.getContext();
                if (baseResponse2 == null || (strLIZ = baseResponse2.status_msg) == null) {
                    strLIZ = C0FEA.LIZ(R.string.__res_0x7f114529);
                }
                C1745020vOz.LJIIIIZZ(context, strLIZ, 0, 12);
            }
        }, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void HV(java.lang.Integer r7) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAnnouncementFragment.HV(java.lang.Integer):void");
    }

    public final void GV(WebcastAnnouncementInfo webcastAnnouncementInfo) {
        Pair pair;
        Integer subscribeStatus;
        boolean z;
        int size;
        int size2;
        List listReversed;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        int iIntValue;
        if (webcastAnnouncementInfo != null) {
            if (IMBlueLinkExp.LIZ()) {
                pair = TuplesKt.to(Integer.valueOf(R.color.__res_0x7f060f02), Boolean.FALSE);
            } else {
                pair = TuplesKt.to(0, Boolean.TRUE);
            }
            SpannableString spannableStringLJIIJ = C20848916bU.LJIIJ(new TextView(getContext()), webcastAnnouncementInfo.getContent(), this.D, ((Number) pair.getFirst()).intValue(), ((Boolean) pair.getSecond()).booleanValue());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("直播时间：");
            sb.append(LiveAdvancedNoticeContent.Companion.toDisplayTime(webcastAnnouncementInfo.getScheduleTime()));
            sb.append('\n');
            sb.append((Object) spannableStringLJIIJ);
            BV().setText(new SpannableString(StringBuilderCache.release(sb)));
            BV().requestLayout();
            SubscribeInfo subscribeInfo = webcastAnnouncementInfo.getSubscribeInfo();
            boolean z2 = true;
            if (subscribeInfo != null) {
                ((View) this.s.getValue()).setVisibility(0);
                TextView textView = (TextView) this.q.getValue();
                if (textView != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    Integer subscribeCount = subscribeInfo.getSubscribeCount();
                    if (subscribeCount != null) {
                        iIntValue = subscribeCount.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    sb2.append(iIntValue);
                    sb2.append(" 人想看");
                    textView.setText(StringBuilderCache.release(sb2));
                }
                Integer subscribeCount2 = subscribeInfo.getSubscribeCount();
                if (subscribeCount2 != null && subscribeCount2.intValue() == 0) {
                    IMViewExtKt.LIZJ((View) this.q.getValue(), 0);
                } else {
                    IMViewExtKt.LIZJ((View) this.q.getValue(), UExKt.LIZIZ(6));
                }
                List<String> localAvatarUrl = subscribeInfo.getLocalAvatarUrl();
                if (localAvatarUrl != null && !localAvatarUrl.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    ConstraintLayout constraintLayoutAV = AV();
                    if (constraintLayoutAV != null) {
                        constraintLayoutAV.setVisibility(8);
                    }
                } else {
                    ConstraintLayout constraintLayoutAV2 = AV();
                    if (constraintLayoutAV2 != null) {
                        constraintLayoutAV2.setVisibility(0);
                    }
                    if (AV() != null) {
                        ConstraintLayout constraintLayoutAV3 = AV();
                        Intrinsics.checkNotNull(constraintLayoutAV3);
                        int childCount = constraintLayoutAV3.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            ConstraintLayout constraintLayoutAV4 = AV();
                            if (constraintLayoutAV4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(constraintLayoutAV4, i)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                            }
                        }
                        List<String> localAvatarUrl2 = subscribeInfo.getLocalAvatarUrl();
                        if (localAvatarUrl2 != null) {
                            List<String> localAvatarUrl3 = subscribeInfo.getLocalAvatarUrl();
                            if (localAvatarUrl3 != null) {
                                size = localAvatarUrl3.size();
                            } else {
                                size = 0;
                            }
                            ConstraintLayout constraintLayoutAV5 = AV();
                            Intrinsics.checkNotNull(constraintLayoutAV5);
                            if (size >= constraintLayoutAV5.getChildCount()) {
                                ConstraintLayout constraintLayoutAV6 = AV();
                                Intrinsics.checkNotNull(constraintLayoutAV6);
                                size2 = constraintLayoutAV6.getChildCount();
                            } else {
                                List<String> localAvatarUrl4 = subscribeInfo.getLocalAvatarUrl();
                                if (localAvatarUrl4 != null) {
                                    size2 = localAvatarUrl4.size();
                                } else {
                                    size2 = 0;
                                }
                            }
                            List<String> listSubList = localAvatarUrl2.subList(0, size2);
                            if (listSubList != null && (listReversed = CollectionsKt___CollectionsKt.reversed(listSubList)) != null) {
                                int i2 = 0;
                                for (Object obj : listReversed) {
                                    int i3 = i2 + 1;
                                    if (i2 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    String str = (String) obj;
                                    ConstraintLayout constraintLayoutAV7 = AV();
                                    SmartAvatarBorderView smartAvatarBorderView = null;
                                    if (constraintLayoutAV7 != null) {
                                        callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(constraintLayoutAV7, i2);
                                    } else {
                                        callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                                    }
                                    if ((callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof SmartAvatarBorderView) && (smartAvatarBorderView = (SmartAvatarBorderView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                                        smartAvatarBorderView.setVisibility(0);
                                        smartAvatarBorderView.setBorderWidth(2);
                                        smartAvatarBorderView.setBorderColor(R.color.__res_0x7f060114);
                                    }
                                    FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartAvatarBorderView);
                                    frescoLoadParams.setCallerId("cause_GroupAnnouncementFragment");
                                    frescoLoadParams.LIZLLL = str;
                                    ImFrescoHelper.loadFresco(frescoLoadParams);
                                    i2 = i3;
                                }
                            }
                        }
                    }
                }
            }
            SubscribeInfo subscribeInfo2 = webcastAnnouncementInfo.getSubscribeInfo();
            if (subscribeInfo2 == null || (subscribeStatus = subscribeInfo2.getSubscribeStatus()) == null || subscribeStatus.intValue() != 0) {
                z2 = false;
            }
            zV().setVisibility(0);
            ((View) this.n.getValue()).setSelected(z2);
            if (z2) {
                ((View) this.n.getValue()).setBackground(ResUtilKt.getDrawable(R.drawable.im_bg_group_announcement_button_comfirm));
                zV().setText(C0FEA.LIZ(R.string.__res_0x7f114285));
                zV().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1740710vI2.LIZJ().getResources(), R.color.ConstTextInverse));
                ((ImageView) this.p.getValue()).setImageResource(R.drawable.im_icon_group_announcement_like_confirm);
                return;
            }
            ((View) this.n.getValue()).setBackground(ResUtilKt.getDrawable(R.drawable.im_bg_group_announcement_button_already));
            zV().setText(C0FEA.LIZ(R.string.__res_0x7f114283));
            zV().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1740710vI2.LIZJ().getResources(), R.color.__res_0x7f060187));
            ((ImageView) this.p.getValue()).setImageResource(R.drawable.im_ic_already_want_to_see);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupAnnouncementFragment onCreate: ");
        sb.append(this.D);
        sb.append(", ");
        sb.append(this.F);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
    }

    public final void IV(IMUser iMUser, boolean z) {
        int i;
        if (getView() == null) {
            return;
        }
        int i2 = 8;
        if (iMUser != null) {
            try {
                ImFrescoHelper.LIZ((AvatarImageView) this.j.getValue(), iMUser.getAvatarThumb(), "GroupAnnouncementFragment");
                ((DmtTextView) this.k.getValue()).setText(iMUser.getDisplayName());
                i = 0;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.gro5", "uusi", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                return;
            }
        } else {
            i = 8;
        }
        ((AvatarImageView) this.j.getValue()).setVisibility(i);
        ((DmtTextView) this.k.getValue()).setVisibility(i);
        DmtTextView dmtTextView = (DmtTextView) this.f10612m.getValue();
        if (z && i == 0) {
            i2 = 0;
        }
        dmtTextView.setVisibility(i2);
        ((View) this.l.getValue()).setVisibility(i);
    }

    public GroupAnnouncementFragment(C06SA c06sa, InterfaceC1834850xjs interfaceC1834850xjs) {
        super(c06sa, interfaceC1834850xjs);
        this.g = new LinkedHashMap();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 317));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 307));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 322));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 306));
        this.f10612m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 321));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 309));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 310));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 308));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 315));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 314));
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 316));
        this.f10613t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 319));
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 320));
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 305));
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 318));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 313));
        this.A = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 311));
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 312));
        this.f10611J = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 794));
    }

    public final void FV(int i, String str, boolean z) {
        int measuredWidth;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        if (!isDestroyed() && !this.K) {
            PopupWindow popupWindowLIZIZ = Options.LIZIZ(getTitleBar(), str, "GroupAnnouncementFragment");
            this.K = true;
            popupWindowLIZIZ.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.16bw
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    this.a.K = false;
                }
            });
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(getTitleBar(), iArr);
            int i2 = iArr[0];
            ImTextTitleBar titleBar = getTitleBar();
            if (titleBar != null) {
                measuredWidth = titleBar.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            int iDp2px = (i2 + (measuredWidth / 2)) - (UnitUtils.dp2px(60.0d) / 2);
            int iDp2px2 = iArr[1] + UnitUtils.dp2px(108.0d);
            View view = (View) this.z.getValue();
            if (view != null) {
                iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
            }
            int iMin = (iDp2px2 - Math.min(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, UnitUtils.dp2px(64.0d))) - UnitUtils.dp2px(75.0d);
            int[] iArr2 = new int[2];
            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextViewBV = BV();
            if (richTextSpanInterceptNoTextViewBV != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(richTextSpanInterceptNoTextViewBV, iArr2);
            }
            if (z && iArr2[1] + i > UnitUtils.dp2px(75.0d) + iMin) {
                iMin = ((i + iArr2[1]) - UnitUtils.dp2px(75.0d)) - UnitUtils.dp2px(10.0d);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindowLIZIZ, BV(), 0, iDp2px, iMin);
        }
    }
}
