package com.ss.android.ugc.aweme.im.innerstream.impl.feed.component;

import X.C1435805cv;
import X.C1708260uRh;
import X.C1708830uSc;
import X.C1732110v4A;
import X.C1733090v5k;
import X.InterfaceC559400Lq3;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.DraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.ABAwemeRecEmojiCheckFilterSetting;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.component.SmallEmojiReplyComponent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeFastEmojiDataManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SmallEmojiReplyComponent implements InterfaceC559400Lq3 {
    public static final /* synthetic */ int LJ = 0;
    public final ViewGroup LIZ;
    public final IMDetailFeedContextImpl LIZIZ;
    public final List<RemoteImageView> LIZJ;
    public final Function0<Unit> LIZLLL;

    @Override // X.InterfaceC559400Lq3
    public final void LIZJ() {
        String strLJIIJ = this.LIZIZ.LJIIJ();
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        C1732110v4A.LIZJ(strLJIIJ);
        if ((((Number) ABAwemeRecEmojiCheckFilterSetting.LIZ.getValue()).intValue() & 2) == 2) {
            Message messageLJIIL = this.LIZIZ.LJIIL();
            if (messageLJIIL != null) {
                Lazy lazy = AwemeFastEmojiDataManager.LIZ;
                AwemeFastEmojiDataManager.LIZJ(new C1733090v5k(messageLJIIL, false, "share_detail", this.LIZIZ.LJIIJ(), true, false, 136), new ALambdaS507S0200000_34(this, messageLJIIL, 100));
                return;
            }
            return;
        }
        this.LIZLLL.invoke();
    }

    public final void LIZ(C1708830uSc c1708830uSc) {
        String str;
        IMModuleTag iMModuleTag = IMModuleTag.EMOJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindEmptyEmoji,resp.status=");
        sb.append(c1708830uSc.LIZ);
        sb.append(",logid=");
        C1708260uRh c1708260uRh = c1708830uSc.LIZIZ;
        if (c1708260uRh != null) {
            str = c1708260uRh.LJFF;
        } else {
            str = null;
        }
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            DraweeView draweeView = (DraweeView) it.next();
            draweeView.setImageDrawable(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(draweeView, null);
        }
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    public SmallEmojiReplyComponent(ViewGroup viewGroup, IMDetailFeedContextImpl imContext) {
        Intrinsics.checkNotNullParameter(imContext, "imContext");
        this.LIZ = viewGroup;
        this.LIZIZ = imContext;
        ArrayList arrayList = new ArrayList();
        this.LIZJ = arrayList;
        this.LIZLLL = new ALambdaS865S0100000_34(this, 824);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ia6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ia7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ia8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
    }

    public final void LIZIZ(final int i, final String str, final List list) {
        View view;
        String text;
        RemoteImageView remoteImageView;
        BaseEmoji baseEmoji;
        ViewGroup viewGroup = this.LIZ;
        final int i2 = 0;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        do {
            List<RemoteImageView> list2 = this.LIZJ;
            BaseEmoji baseEmoji2 = null;
            if (list2 != null) {
                view = (View) ((ArrayList) list2).get(i2);
            } else {
                view = null;
            }
            if (list != null && (baseEmoji = (BaseEmoji) list.get(i2)) != null) {
                text = baseEmoji.getText();
            } else {
                text = null;
            }
            C1435805cv.LIZIZ(view, String.valueOf(text));
            ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
            List<RemoteImageView> list3 = this.LIZJ;
            if (list3 != null) {
                remoteImageView = (RemoteImageView) ((ArrayList) list3).get(i2);
            } else {
                remoteImageView = null;
            }
            if (list != null) {
                baseEmoji2 = (BaseEmoji) list.get(i2);
            }
            smartAdapter.bindBaseEmoji(remoteImageView, baseEmoji2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) ((ArrayList) this.LIZJ).get(i2), new View.OnClickListener() { // from class: X.0v46
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1732070v46.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1732070v46 viewOnClickListenerC1732070v46, View view2) {
                    boolean z;
                    String aid;
                    long jLongValue;
                    String text2;
                    String text3;
                    boolean z2;
                    String aid2;
                    BaseEmoji baseEmoji3;
                    BaseEmoji baseEmoji4;
                    String aid3;
                    Aweme forwardItem;
                    viewOnClickListenerC1732070v46.getClass();
                    String simpleName = null;
                    if (!C1373505Ja.LIZIZ(view2, 1200)) {
                        Intrinsics.checkNotNull(view2);
                        SmallEmojiReplyComponent smallEmojiReplyComponent = viewOnClickListenerC1732070v46.a;
                        Aweme awemeLJIIJJI = smallEmojiReplyComponent.LIZIZ.LJIIJJI();
                        if (awemeLJIIJJI != null && !awemeLJIIJJI.isCanPlay()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z || (awemeLJIIJJI != null && (forwardItem = awemeLJIIJJI.getForwardItem()) != null && !forwardItem.isCanPlay())) {
                            UIUtils.displayToast(smallEmojiReplyComponent.LIZIZ.LJIIIZ(), R.string.__res_0x7f11b77c);
                        } else {
                            IMDetailFeedContextImpl iMDetailFeedContextImpl = smallEmojiReplyComponent.LIZIZ;
                            Aweme awemeLJIIJJI2 = iMDetailFeedContextImpl.LJIIJJI();
                            if (awemeLJIIJJI2 != null) {
                                aid = awemeLJIIJJI2.getAid();
                            } else {
                                aid = null;
                            }
                            if (!TextUtils.isEmpty(aid) && ((Set) iMDetailFeedContextImpl.f10639m.getValue()).contains(aid)) {
                                UIUtils.displayToast(smallEmojiReplyComponent.LIZIZ.LJIIIZ(), R.string.__res_0x7f1122d3);
                            } else {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                int iLIZIZ = C1732110v4A.LIZIZ(smallEmojiReplyComponent.LIZIZ.LJIIJ());
                                String strLJIIJ = smallEmojiReplyComponent.LIZIZ.LJIIJ();
                                if (strLJIIJ == null) {
                                    strLJIIJ = "";
                                }
                                SparseArray sparseArrayLIZ = C1732110v4A.LIZ(strLJIIJ);
                                Long l = (Long) sparseArrayLIZ.get(iLIZIZ - 5);
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                if (sparseArrayLIZ.size() == 5 && jCurrentTimeMillis - jLongValue < 60000) {
                                    UIUtils.displayToast(smallEmojiReplyComponent.LIZIZ.LJIIIZ(), R.string.__res_0x7f114892);
                                } else {
                                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                    if (!platformAbility.getAccount().isLogin()) {
                                        Aweme awemeLJIIJJI3 = smallEmojiReplyComponent.LIZIZ.LJIIJJI();
                                        if (awemeLJIIJJI3 != null) {
                                            aid3 = awemeLJIIJJI3.getAid();
                                        } else {
                                            aid3 = null;
                                        }
                                        String string = smallEmojiReplyComponent.LIZIZ.LJIIIZ().getString(R.string.__res_0x7f111618);
                                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        InterfaceC1745400vPb account = platformAbility.getAccount();
                                        Context contextLJIIIZ = smallEmojiReplyComponent.LIZIZ.LJIIIZ();
                                        Intrinsics.checkNotNull(contextLJIIIZ, "null cannot be cast to non-null type android.app.Activity");
                                        String strLJIILJJIL = smallEmojiReplyComponent.LIZIZ.LJIILJJIL();
                                        if (strLJIILJJIL == null) {
                                            strLJIILJJIL = "";
                                        }
                                        C0VSS c0vss = new C0VSS();
                                        c0vss.LIZ.putString("login_title", string);
                                        c0vss.LIZ.putString("group_id", aid3);
                                        c0vss.LIZ.putString("log_pb", platformAbility.getLegacy().LJIIZILJ(aid3));
                                        account.LJIIIIZZ(contextLJIIIZ, strLJIILJJIL, "click_type_comment", c0vss.LIZ, null, null);
                                    } else {
                                        C1837460xo5.LIZ(viewOnClickListenerC1732070v46.a.LIZIZ.LJIIIZ());
                                        int i3 = 0;
                                        String emojiText = "";
                                        do {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(emojiText);
                                            List list4 = list;
                                            if (list4 == null || (baseEmoji4 = (BaseEmoji) list4.get(i2)) == null || (text2 = baseEmoji4.getText()) == null) {
                                                text2 = "";
                                            }
                                            sb.append(text2);
                                            emojiText = StringBuilderCache.release(sb);
                                            i3++;
                                        } while (i3 < 3);
                                        SmallEmojiReplyComponent smallEmojiReplyComponent2 = viewOnClickListenerC1732070v46.a;
                                        List list5 = list;
                                        if (list5 != null && (baseEmoji3 = (BaseEmoji) list5.get(i2)) != null) {
                                            text3 = baseEmoji3.getText();
                                        } else {
                                            text3 = null;
                                        }
                                        int i4 = i2;
                                        if (i4 < i) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        String str2 = str;
                                        smallEmojiReplyComponent2.getClass();
                                        String str3 = C1848800y6N.LIZ;
                                        Aweme awemeLJIIJJI4 = smallEmojiReplyComponent2.LIZIZ.LJIIJJI();
                                        if (awemeLJIIJJI4 != null) {
                                            aid2 = awemeLJIIJJI4.getAid();
                                        } else {
                                            aid2 = null;
                                        }
                                        C1848800y6N.LJIIJJI(i4, "share_detail", text3, str2, aid2, z2);
                                        C1732120v4B c1732120v4B = new C1732120v4B();
                                        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
                                        c1732120v4B.LIZ = emojiText;
                                        c1732120v4B.LIZLLL = true;
                                        c1732120v4B.LJ = true;
                                        C1728650uya c1728650uya = new C1728650uya();
                                        c1728650uya.LIZIZ = i2;
                                        c1728650uya.LIZ = str;
                                        c1732120v4B.LJI = c1728650uya;
                                        viewOnClickListenerC1732070v46.a.LIZIZ.LJIJJ(c1732120v4B.LIZ());
                                        int iLIZIZ2 = C1732110v4A.LIZIZ(viewOnClickListenerC1732070v46.a.LIZIZ.LJIIJ());
                                        String conversationId = viewOnClickListenerC1732070v46.a.LIZIZ.LJIIJ();
                                        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                                        C1732110v4A.LIZIZ.put(conversationId, Integer.valueOf(iLIZIZ2 + 1));
                                        C1731950v3u.LIZIZ(viewOnClickListenerC1732070v46.a.LIZIZ.LJIIIIZZ(), "quick_emoji");
                                    }
                                }
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(viewOnClickListenerC1732070v46.toString());
                            sb2.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.inn15.im.f.com3.SmallEmojiReplyComponent$bindFastEmoji$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_innerstream_impl_feed_component_SmallEmojiReplyComponent$bindFastEmoji$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            i2++;
        } while (i2 < 3);
    }
}
