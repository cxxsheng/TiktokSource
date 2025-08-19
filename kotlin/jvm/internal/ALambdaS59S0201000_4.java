package kotlin.jvm.internal;

import X.C09ET;
import X.C0U51;
import X.C1305620jyH;
import X.C1311300k7R;
import X.C1311310k7S;
import X.C1359880lNn;
import X.C2221008gH;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.model.TeenAlbumCollectResponse;
import com.ss.android.ugc.aweme.teen.albumfeed.utils.TeenAlbumCollectHelper;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewHistoryTextAdapter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ALambdaS59S0201000_4 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS59S0201000_4 aLambdaS59S0201000_4, Object obj) {
        Pair pair = (Pair) obj;
        if (((C0U51) aLambdaS59S0201000_4.l1).c == ((Number) pair.getFirst()).intValue() && aLambdaS59S0201000_4.i2 == ((Number) pair.getSecond()).intValue()) {
            ((C2221008gH) aLambdaS59S0201000_4.l0).b.setVisibility(0);
        } else {
            ((C2221008gH) aLambdaS59S0201000_4.l0).b.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS59S0201000_4 aLambdaS59S0201000_4, Object obj) {
        Pair pair = (Pair) obj;
        if (((NewHistoryTextAdapter) aLambdaS59S0201000_4.l1).a == ((Number) pair.getFirst()).intValue() && aLambdaS59S0201000_4.i2 - 1 == ((Number) pair.getSecond()).intValue()) {
            View view = ((C1359880lNn) ((RecyclerView.ViewHolder) aLambdaS59S0201000_4.l0)).c;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            View view2 = ((C1359880lNn) ((RecyclerView.ViewHolder) aLambdaS59S0201000_4.l0)).c;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS59S0201000_4 aLambdaS59S0201000_4, Object obj) {
        int i;
        int i2;
        String imprId;
        String imprId2;
        TeenAlbumCollectResponse teenAlbumCollectResponse = (TeenAlbumCollectResponse) obj;
        int i3 = 1;
        if (teenAlbumCollectResponse.status_code == 0) {
            C1311300k7R.LIZIZ(((C1311310k7S) aLambdaS59S0201000_4.l0).LIZ);
            Keva repo = Keva.getRepo("repo_has_used_album_collect");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has_collect_album");
            C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
            sb.append(c1305620jyH.getCurUserId());
            int i4 = repo.getInt(StringBuilderCache.release(sb), 0);
            TeenAlbumCollectHelper teenAlbumCollectHelper = (TeenAlbumCollectHelper) aLambdaS59S0201000_4.l1;
            TeenAlbumInfo teenAlbumInfo = teenAlbumCollectHelper.LIZJ;
            String str = "";
            if (aLambdaS59S0201000_4.i2 == 1) {
                teenAlbumCollectHelper.LIZ.U = true;
                Keva repo2 = Keva.getRepo("repo_has_used_album_collect");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("has_collect_album");
                sb2.append(c1305620jyH.getCurUserId());
                repo2.storeInt(StringBuilderCache.release(sb2), i4 + 1);
                TeenAlbumCollectHelper teenAlbumCollectHelper2 = (TeenAlbumCollectHelper) aLambdaS59S0201000_4.l1;
                LogPbBean logPb = teenAlbumCollectResponse.getLogPb();
                if (logPb != null && (imprId2 = logPb.getImprId()) != null) {
                    str = imprId2;
                }
                teenAlbumCollectHelper2.LIZ("teen_favourite", str);
                i2 = 1;
            } else {
                teenAlbumCollectHelper.LIZ.U = false;
                Keva repo3 = Keva.getRepo("repo_has_used_album_collect");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("has_collect_album");
                sb3.append(c1305620jyH.getCurUserId());
                String strRelease = StringBuilderCache.release(sb3);
                if (i4 > 0) {
                    i = i4 - 1;
                } else {
                    i = 0;
                }
                repo3.storeInt(strRelease, i);
                TeenAlbumCollectHelper teenAlbumCollectHelper3 = (TeenAlbumCollectHelper) aLambdaS59S0201000_4.l1;
                LogPbBean logPb2 = teenAlbumCollectResponse.getLogPb();
                if (logPb2 != null && (imprId = logPb2.getImprId()) != null) {
                    str = imprId;
                }
                teenAlbumCollectHelper3.LIZ("teen_favourite_cancel", str);
                i2 = 0;
            }
            teenAlbumInfo.setCollectStatus(i2);
            ((TeenAlbumCollectHelper) aLambdaS59S0201000_4.l1).LIZIZ();
            final TeenAlbumCollectHelper teenAlbumCollectHelper4 = (TeenAlbumCollectHelper) aLambdaS59S0201000_4.l1;
            if (!teenAlbumCollectHelper4.LIZ.U) {
                DuxPopover duxPopover = teenAlbumCollectHelper4.LJII;
                if (duxPopover != null) {
                    duxPopover.LJFF();
                }
                teenAlbumCollectHelper4.LJII = null;
                Context context = teenAlbumCollectHelper4.LIZ.getContext();
                if (context != null) {
                    DuxToast.showText(context, UiExtKt.LJIILJJIL(R.string.__res_0x7f11884c));
                }
            } else {
                TimonTransmit.android_view_View_post(teenAlbumCollectHelper4.LIZIZ, new Runnable() { // from class: X.08dF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewInflate = LayoutInflater.from(teenAlbumCollectHelper4.LJIIIZ).inflate(R.layout.__res_0x7f0d361b, (ViewGroup) null);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a3v);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS42S0100000_4(teenAlbumCollectHelper4, 541));
                        if (teenAlbumCollectHelper4.LJIIJ) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.divider);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0dz_res_0x7f0aac03);
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                            double d = 12.0f;
                            layoutParams.leftMargin = UnitUtils.dp2px(d);
                            layoutParams.rightMargin = UnitUtils.dp2px(d);
                            layoutParams.topMargin = UnitUtils.dp2px(d);
                            layoutParams.bottomMargin = UnitUtils.dp2px(d);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams);
                        }
                        TeenAlbumCollectHelper teenAlbumCollectHelper5 = teenAlbumCollectHelper4;
                        FragmentActivity fragmentActivity = teenAlbumCollectHelper5.LJIIIZ;
                        if (fragmentActivity == null) {
                            return;
                        }
                        DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivity);
                        builder.setUseDefaultView(false);
                        Intrinsics.checkNotNull(viewInflate);
                        builder.setView(viewInflate);
                        builder.LJJIIJ = true;
                        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6393B44"));
                        teenAlbumCollectHelper5.LJII = builder.build();
                        TeenAlbumCollectHelper teenAlbumCollectHelper6 = teenAlbumCollectHelper4;
                        DuxPopover duxPopover2 = teenAlbumCollectHelper6.LJII;
                        if (duxPopover2 != null) {
                            duxPopover2.show(teenAlbumCollectHelper6.LIZIZ, 48, true, 0.0f, 0, 0);
                        }
                    }
                });
            }
            EventBusWrapper.post(new C09ET(((TeenAlbumCollectHelper) aLambdaS59S0201000_4.l1).LIZJ));
        } else {
            DmtToast.makeNeutralToast(UiExtKt.LJI(), UiExtKt.LJIILJJIL(R.string.__res_0x7f11891f)).show();
            ((C1311310k7S) aLambdaS59S0201000_4.l0).LJ = 1;
            if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                i3 = 2;
            }
            C1311300k7R.LIZ(Integer.valueOf(i3), ((C1311310k7S) aLambdaS59S0201000_4.l0).LIZ, teenAlbumCollectResponse.status_msg);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0201000_4(C0U51 c0u51, int i, C2221008gH c2221008gH, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c0u51;
        this.i2 = i;
        this.l0 = c2221008gH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0201000_4(NewHistoryTextAdapter newHistoryTextAdapter, int i, RecyclerView.ViewHolder viewHolder, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = newHistoryTextAdapter;
        this.i2 = i;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0201000_4(C1311310k7S c1311310k7S, TeenAlbumCollectHelper teenAlbumCollectHelper, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1311310k7S;
        this.l1 = teenAlbumCollectHelper;
        this.i2 = i;
    }
}
