package com.ss.android.ugc.aweme.challenge.commercialize.ui;

import X.C1330450kcK;
import X.InterfaceC1331000kdD;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.commercialize.ui.CommerceSubChallengeAwemeListFragment;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.discover.model.SubChallenge;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class CommerceSubChallengeAwemeListFragment extends C1330450kcK implements InterfaceC1331000kdD {

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f8854Y = 0;
    public SubChallenge U;
    public boolean V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public String f8855X;

    @Override // X.C1330450kcK, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC1330760kcp
    public final boolean Ul() {
        return false;
    }

    @Override // X.C1330450kcK, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/challenge/commercialize/ui/CommerceSubChallengeAwemeListFragment";
    }

    @Override // X.C1330450kcK, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommerceSubChallengeAwemeListFragment";
    }

    @Override // X.C1330450kcK, X.InterfaceC1330880kd1
    public final String getTitle() {
        return this.f8855X;
    }

    @Override // X.C1330450kcK, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final DetailAwemeListFragment.DetailAwemeListProvider vV() {
        final ChallengeDetailParam challengeDetailParamPV = PV();
        return new CommerceSubChallengeAwemeListProvider(challengeDetailParamPV) { // from class: com.ss.android.ugc.aweme.challenge.commercialize.ui.CommerceSubChallengeAwemeListFragment$createProviderByParam$1
            @Override // com.ss.android.ugc.aweme.challenge.commercialize.ui.CommerceSubChallengeAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
            public /* bridge */ /* synthetic */ Function5 getSpanGroupIndex() {
                return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanGroupIndex(this);
            }

            @Override // com.ss.android.ugc.aweme.challenge.commercialize.ui.CommerceSubChallengeAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
            public /* bridge */ /* synthetic */ Function5 getSpanIndex() {
                return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanIndex(this);
            }

            @Override // com.ss.android.ugc.aweme.challenge.commercialize.ui.CommerceSubChallengeAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
            public /* bridge */ /* synthetic */ Function1 getSpanSize() {
                return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanSize(this);
            }

            @Override // com.ss.android.ugc.aweme.challenge.commercialize.ui.CommerceSubChallengeAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
            public View onCreateHeaderView(ViewGroup viewGroup) throws Throwable {
                SubChallenge subChallenge;
                String desc;
                final String desc2;
                int i;
                String str;
                if (viewGroup == null || (subChallenge = this.this$0.U) == null || (desc = subChallenge.getDesc()) == null || desc.length() == 0) {
                    return null;
                }
                final CommerceSubChallengeAwemeListFragment commerceSubChallengeAwemeListFragment = this.this$0;
                SubChallenge subChallenge2 = commerceSubChallengeAwemeListFragment.U;
                if (subChallenge2 == null || (desc2 = subChallenge2.getDesc()) == null) {
                    desc2 = "";
                }
                if (commerceSubChallengeAwemeListFragment.W) {
                    i = R.layout.__res_0x7f0d062a;
                } else {
                    i = R.layout.__res_0x7f0d0629;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(commerceSubChallengeAwemeListFragment.getContext()), i, viewGroup, false);
                final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_desc);
                textView.setText(desc2);
                textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0X1V
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                        if (view != null) {
                            final CommerceSubChallengeAwemeListFragment commerceSubChallengeAwemeListFragment2 = commerceSubChallengeAwemeListFragment;
                            final TextView textView2 = textView;
                            final String str2 = desc2;
                            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0X1U
                                public CallbackRunnable _d_p;

                                /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(1:4)(8:5|(0)|13|(1:15)(1:25)|16|(2:18|(1:20)(1:23))(1:24)|21|22)|26|7|(2:9|12)|13|(0)(0)|16|(0)(0)|21|22) */
                                /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
                                
                                    r6 = move-exception;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
                                
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.s.a.u.aw.cha2.com1.ui.com200", "cal5ell", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6);
                                 */
                                /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
                                /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a9  */
                                /* JADX WARN: Removed duplicated region for block: B:25:0x00ad  */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void run() {
                                    /*
                                        r12 = this;
                                        com.ss.android.ugc.aweme.challenge.commercialize.ui.CommerceSubChallengeAwemeListFragment r5 = r2
                                        android.widget.TextView r3 = r1
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                                        java.lang.String r8 = r3
                                        r5.getClass()
                                        android.text.Layout r0 = r3.getLayout()
                                        int r2 = r0.getLineCount()
                                        r1 = 0
                                        r0 = 2
                                        if (r2 <= r0) goto L27
                                        int r0 = r8.length()
                                        int r0 = r0 / r2
                                        int r0 = r0 * 2
                                        java.lang.CharSequence r7 = r8.subSequence(r1, r0)
                                        r3.setText(r7)
                                        goto L2a
                                    L27:
                                        r7 = r8
                                        if (r2 < r0) goto L48
                                    L2a:
                                        r8.toString()     // Catch: java.lang.Throwable -> L34
                                        int r0 = com.ss.android.ugc.aweme.challenge.commercialize.ui.CommerceSubChallengeAwemeListFragment.RV(r3, r8)     // Catch: java.lang.Throwable -> L34
                                        if (r0 <= 0) goto L48
                                        goto L44
                                    L34:
                                        r6 = move-exception
                                        java.lang.String r4 = "java/lang/Throwable"
                                        java.lang.String r2 = "1"
                                        java.lang.String r1 = "c.s.a.u.aw.cha2.com1.ui.com200"
                                        java.lang.String r0 = "cal5ell"
                                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r4, r2)
                                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6)
                                        goto L48
                                    L44:
                                        java.lang.CharSequence r7 = r8.subSequence(r1, r0)
                                    L48:
                                        android.text.SpannableStringBuilder r4 = new android.text.SpannableStringBuilder
                                        r4.<init>(r7)
                                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r7)
                                        if (r0 == 0) goto Lad
                                        java.lang.String r6 = " 查看详情 >"
                                    L55:
                                        r4.append(r6)
                                        int r1 = r7.length()
                                        r7 = 32
                                        r8 = 0
                                        r10 = 6
                                        r11 = 0
                                        r9 = r8
                                        int r0 = kotlin.text.StringsKt.indexOf$default(r6, r7, r8, r9, r10, r11)
                                        int r1 = r1 + r0
                                        int r7 = r1 + 1
                                        android.text.style.ForegroundColorSpan r6 = new android.text.style.ForegroundColorSpan
                                        android.content.Context r0 = r3.getContext()
                                        android.content.res.Resources r1 = r0.getResources()
                                        boolean r0 = r5.W
                                        if (r0 == 0) goto La9
                                        boolean r0 = r5.V
                                        if (r0 == 0) goto La5
                                        r0 = 2131101292(0x7f06066c, float:1.781499E38)
                                    L7e:
                                        int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
                                        r6.<init>(r0)
                                        int r0 = r4.length()
                                        r2 = 33
                                        r4.setSpan(r6, r7, r0, r2)
                                        X.0kcc r1 = new X.0kcc
                                        r1.<init>()
                                        int r0 = r4.length()
                                        r4.setSpan(r1, r7, r0, r2)
                                        r3.setText(r4)
                                        android.text.method.MovementMethod r0 = android.text.method.LinkMovementMethod.getInstance()
                                        r3.setMovementMethod(r0)
                                        return
                                    La5:
                                        r0 = 2131101291(0x7f06066b, float:1.7814988E38)
                                        goto L7e
                                    La9:
                                        r0 = 2131099901(0x7f0600fd, float:1.7812168E38)
                                        goto L7e
                                    Lad:
                                        java.lang.String r6 = "... 查看详情 >"
                                        goto L55
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C0X1U.run():void");
                                }
                            }, 200L);
                        }
                        textView.removeOnLayoutChangeListener(this);
                    }
                });
                if (commerceSubChallengeAwemeListFragment.W) {
                    if (commerceSubChallengeAwemeListFragment.V) {
                        str = "#C0FFFFFF";
                    } else {
                        str = "#161823";
                    }
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        };
    }

    public CommerceSubChallengeAwemeListFragment() {
        String name;
        SubChallenge subChallenge = this.U;
        this.f8855X = (subChallenge == null || (name = subChallenge.getName()) == null) ? "" : name;
    }

    @Override // X.C1330450kcK, X.InterfaceC1330880kd1
    public final void setTitle(String str) {
        this.f8855X = str;
    }

    @Override // X.C1330450kcK, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final void initArguments(Bundle arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        super.initArguments(arguments);
        this.U = (SubChallenge) arguments.getParcelable("detail_sub_challenge");
        this.V = arguments.getBoolean("is_light_text");
        this.W = arguments.getBoolean("use_update_version");
    }

    public static int RV(TextView textView, String str) {
        int length = str.length();
        int i = 0;
        while (i <= length) {
            int i2 = ((length - i) / 2) + i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) str.subSequence(0, i2));
            sb.append("... 查看详情 >");
            textView.setText(StringBuilderCache.release(sb));
            int lineCount = textView.getLayout().getLineCount();
            if (lineCount < 2) {
                i = i2 + 1;
            } else if (lineCount > 2) {
                length = i2 - 1;
            } else {
                i = i2 + 1;
                if (i > str.length()) {
                    return i2;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((Object) str.subSequence(0, i));
                sb2.append("... 查看详情 >");
                textView.setText(StringBuilderCache.release(sb2));
                if (textView.getLayout().getLineCount() > 2) {
                    return i2;
                }
            }
        }
        return -1;
    }
}
