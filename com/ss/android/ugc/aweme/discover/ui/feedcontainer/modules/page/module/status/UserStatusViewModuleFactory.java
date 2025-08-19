package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.status;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Feedback;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class UserStatusViewModuleFactory implements IModule.IFactory {
    public static volatile UserStatusViewModuleFactory LIZ;

    public static UserStatusViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (UserStatusViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new UserStatusViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "user";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "status_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        final StatusViewConfig statusViewConfig;
        if (obj instanceof StatusViewConfig) {
            statusViewConfig = (StatusViewConfig) obj;
        } else {
            statusViewConfig = null;
        }
        return new StatusViewModule(statusViewConfig) { // from class: X.0ZAR
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
            public final void Q0(C898510Z6o c898510Z6o, Map map) {
                C0ZAZ c0zaz;
                C0ZHL c0zhlB0;
                Context context;
                List<FeedStructModel> flatList;
                Boolean boolValueOf;
                reset();
                if (c898510Z6o == null || (flatList = c898510Z6o.getFlatList()) == null || (boolValueOf = Boolean.valueOf(flatList.isEmpty())) == null || Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    KeyEvent.Callback statusView = M0().getStatusView(1);
                    if ((statusView instanceof C0ZAZ) && (c0zaz = (C0ZAZ) statusView) != null && (c0zhlB0 = B0()) != null && (context = c0zhlB0.LIZ) != null) {
                        try {
                            c0zaz.setStatus(T0(context, c898510Z6o));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.sta12.use86", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        R0();
                        InterfaceC891850Ys0<FeedModel> interfaceC891850Ys0L0 = L0();
                        if (interfaceC891850Ys0L0 != null) {
                            interfaceC891850Ys0L0.LLLLLLL();
                        }
                    }
                }
            }

            public final DmtDefaultStatus T0(Context context, final C898510Z6o c898510Z6o) {
                BusinessConfig businessConfig;
                Feedback feedback;
                int length;
                int length2;
                if (c898510Z6o == null || (businessConfig = c898510Z6o.c) == null || (feedback = businessConfig.getFeedback()) == null) {
                    return null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(feedback.textFirst);
                sb.append(feedback.textSecond);
                sb.append(" >");
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                final String str = feedback.url;
                String str2 = feedback.textFirst;
                if (str2 != null) {
                    length = str2.length();
                } else {
                    length = 0;
                }
                String str3 = feedback.textSecond;
                if (str3 != null) {
                    length2 = str3.length();
                } else {
                    length2 = 0;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0Z0G
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setUnderlineText(false);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:23:0x0042 A[PHI: r7
                      0x0042: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:22:0x0040, B:20:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6 A[PHI: r7
                      0x00c6: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:22:0x0040, B:24:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // android.text.style.ClickableSpan
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onClick(android.view.View r11) {
                        /*
                            r10 = this;
                            java.lang.String r0 = "textView"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                            java.lang.String r2 = r1
                            if (r2 == 0) goto Lc5
                            X.0ZAR r0 = r2
                            X.0Z6o r5 = r3
                            r0.getClass()
                            java.lang.String r4 = "search_id"
                            java.lang.String r9 = ""
                            if (r5 == 0) goto L28
                            com.google.gson.JsonObject r0 = r5.getLog()
                            if (r0 == 0) goto L28
                            com.google.gson.JsonElement r0 = r0.get(r4)
                            if (r0 == 0) goto L28
                            java.lang.String r8 = r0.getAsString()
                            if (r8 != 0) goto L29
                        L28:
                            r8 = r9
                        L29:
                            java.lang.String r3 = "search_keyword"
                            if (r5 == 0) goto L3f
                            com.google.gson.JsonObject r0 = r5.getLog()
                            if (r0 == 0) goto L3f
                            com.google.gson.JsonElement r0 = r0.get(r3)
                            if (r0 == 0) goto L3f
                            java.lang.String r7 = r0.getAsString()
                            if (r7 != 0) goto L42
                        L3f:
                            r7 = r9
                            if (r5 == 0) goto Lc6
                        L42:
                            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r5.getLogPb()
                            if (r0 == 0) goto Lc6
                            X.0Ycn r1 = X.C1972707hK.LIZ
                            java.lang.String r0 = r0.getImprId()
                            java.lang.String r6 = r1.LJFF(r0)
                            java.lang.String r0 = "getLogPbString(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
                        L57:
                            if (r5 == 0) goto L66
                            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r5.getLogPb()
                            if (r0 == 0) goto L66
                            java.lang.String r0 = r0.getImprId()
                            if (r0 == 0) goto L66
                            r9 = r0
                        L66:
                            X.029F r2 = X.C029G.LIZ(r2)
                            java.lang.String r0 = "experimental_adjust_pan"
                            java.lang.String r1 = "1"
                            r2.LIZ(r0, r1)
                            java.lang.String r0 = "experimental_fix_status_bar"
                            r2.LIZ(r0, r1)
                            r2.LIZ(r4, r8)
                            r2.LIZ(r3, r7)
                            java.lang.String r0 = "log_pb"
                            r2.LIZ(r0, r6)
                            java.lang.String r0 = "imp_id"
                            r2.LIZ(r0, r9)
                            java.lang.String r0 = "enter_from"
                            java.lang.String r5 = "search_result"
                            r2.LIZ(r0, r5)
                            java.lang.String r4 = "search_content_type"
                            java.lang.String r3 = "aweme_user_page"
                            r2.LIZ(r4, r3)
                            X.C2249061Cth.LIZLLL()
                            X.1Cth r1 = X.C2249061Cth.LJFF
                            android.net.Uri r0 = r2.LIZIZ()
                            java.lang.String r0 = r0.toString()
                            r1.LJIIIZ(r0)
                            com.ss.android.ugc.aweme.search.mob.SearchFeedbackClickMobEvent r2 = new com.ss.android.ugc.aweme.search.mob.SearchFeedbackClickMobEvent
                            r2.<init>()
                            r2.LJJLIIIJ(r9)
                            r2.LJJLIIIJL(r6)
                            r2.LJJZ(r7)
                            r2.LJJLL(r8)
                            r2.LJJIJIIJI(r5)
                            r2.LJJI(r4, r3)
                            java.lang.String r1 = "-1"
                            java.lang.String r0 = "feedback_rank"
                            r2.LJJI(r0, r1)
                            r2.post()
                        Lc5:
                            return
                        Lc6:
                            r6 = r9
                            goto L57
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0Z0G.onClick(android.view.View):void");
                    }
                }, length2, spannableString.length(), 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600fd)), length - 1, spannableString.length(), 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198)), 0, length, 33);
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
                builder.LIZLLL(R.drawable.__res_0x7f0840c0);
                builder.LIZ.LJIILLIIL = true;
                builder.title(R.string.__res_0x7f11b499);
                builder.LIZIZ(spannableString);
                return builder.build();
            }
        };
    }
}
