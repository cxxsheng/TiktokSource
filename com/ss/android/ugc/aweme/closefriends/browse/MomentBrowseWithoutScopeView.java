package com.ss.android.ugc.aweme.closefriends.browse;

import X.C04HK;
import X.C0XNL;
import X.C114A;
import X.C114B;
import X.C1401780mTN;
import X.C1401790mTO;
import X.C1401810mTQ;
import X.C1402410mUO;
import X.C1HGI;
import X.C963790b4w;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.moment.view.AvatarGroupView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes24.dex */
public final class MomentBrowseWithoutScopeView extends FrameLayout implements C114B {
    public static final /* synthetic */ int k = 0;
    public Aweme a;
    public boolean b;
    public C1401790mTO c;
    public int d;
    public int e;
    public int f;
    public TextView g;
    public View h;
    public AvatarGroupView i;
    public TextView j;

    @Override // X.C114B
    public final void onLoadMoreFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.C114B
    public final void onLoadMoreResult(List<BrowseItem> list, boolean z, boolean z2, long j, long j2, String str) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.C114B
    public final void onLoading() {
    }

    @Override // X.C114B
    public final void onLoadingMore() {
    }

    @Override // X.C114B
    public final void onRefreshFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.C114B
    public void setBrowseRecordListListener(C114A c114a) {
    }

    public final void LIZIZ() {
        setIconContainerVisible(false);
        setAvatarsViewVisible(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    public final String getEnterFrom() {
        if (this.b) {
            return "close_friends_moment";
        }
        return "from_friends_tab";
    }

    private final void setAvatarsViewVisible(boolean z) {
        int i;
        View view = this.h;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    private final void setIconContainerVisible(boolean z) {
        int i;
        TextView textView = this.g;
        if (textView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public static String LIZ(long j) {
        String strLIZ = C1HGI.LIZ(j);
        if (strLIZ == null) {
            strLIZ = String.valueOf(j);
        }
        NewMomentBrowseRecordBarConfig.LIZ.getClass();
        String strLIZ2 = ((C1401810mTQ) NewMomentBrowseRecordBarConfig.LIZJ.getValue()).LIZ();
        if (strLIZ2 != null) {
            String str = String.format(strLIZ2, Arrays.copyOf(new Object[]{strLIZ}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return null;
    }

    private final void setBrowseRecordTextWithoutAvatar(String str) {
        TextView textView;
        if (str != null && str.length() != 0) {
            setAvatarsViewVisible(false);
            setIconContainerVisible(true);
            C1401790mTO c1401790mTO = this.c;
            if (c1401790mTO != null && c1401790mTO.LJI && (textView = this.g) != null) {
                textView.setAlpha(0.5f);
            }
            TextView textView2 = this.g;
            if (textView2 != null) {
                textView2.setText(str);
                return;
            }
            return;
        }
        LIZIZ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMomentBrowseDialogEvent(C1401780mTN event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ && this.b && getVisibility() == 0) {
            String str = event.LIZIZ;
            Aweme aweme = this.a;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                C1402410mUO.LJIILL(event.LIZJ);
            }
        }
    }

    @Subscribe
    public final void onMomentBrowseRecordUpdateEvent(C963790b4w event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        Aweme aweme = this.a;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            LIZLLL(event.LIZJ, event.LIZIZ, event.LIZLLL);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.bro24.MomentBrowseWithoutScopeView", "com_ss_android_ugc_aweme_closefriends_browse_MomentBrowseWithoutScopeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentBrowseWithoutScopeView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0ff5, this, true);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b4y);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pd7);
        this.i = (AvatarGroupView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4mt_res_0x7f0ac6ac);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pdv);
        this.d = 32;
        this.e = 3;
        this.f = 24;
    }

    public final void LIZJ(long j, List list) {
        boolean z;
        UrlModel avatarThumb;
        List listSlice = list;
        if (listSlice == null) {
            return;
        }
        setAvatarsViewVisible(true);
        setIconContainerVisible(false);
        AvatarGroupView avatarGroupView = this.i;
        if (avatarGroupView != null) {
            if (listSlice.size() >= 3) {
                listSlice = CollectionsKt___CollectionsKt.slice(listSlice, new IntRange(0, 2));
            }
            int iLIZIZ = DimensUtilKt.LIZIZ(Integer.valueOf(this.d));
            int iLIZIZ2 = DimensUtilKt.LIZIZ(Integer.valueOf(this.e));
            int iLIZIZ3 = DimensUtilKt.LIZIZ(Integer.valueOf(this.f));
            avatarGroupView.d = listSlice;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(avatarGroupView);
            if (listSlice != null) {
                int i = 0;
                for (Object obj : listSlice) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    BrowseItem browseItem = (BrowseItem) obj;
                    Context context = avatarGroupView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (i > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C04HK c04hk = new C04HK(context, iLIZIZ, iLIZIZ2, iLIZIZ3, z);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iLIZIZ, iLIZIZ);
                    layoutParams.setMargins(i * iLIZIZ3, 0, 0, 0);
                    layoutParams.gravity = 16;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04hk, layoutParams);
                    GenericDraweeHierarchy hierarchy = c04hk.getHierarchy();
                    hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                    hierarchy.setFailureImage(R.color.__res_0x7f060078);
                    hierarchy.setPlaceholderImage(R.color.__res_0x7f060078);
                    User user = browseItem.getUser();
                    if (user != null) {
                        avatarThumb = user.getAvatarThumb();
                    } else {
                        avatarThumb = null;
                    }
                    FrescoHelper.LJIIJJI(avatarThumb, c04hk);
                    avatarGroupView.addView(c04hk);
                    i = i2;
                }
            }
        }
        TextView textView = this.j;
        if (textView != null) {
            textView.setText(LIZ(j));
        }
    }

    public final void LIZLLL(long j, List list, boolean z) {
        if (j == -1) {
            LIZIZ();
            return;
        }
        if (j == 0) {
            NewMomentBrowseRecordBarConfig.LIZ.getClass();
            setBrowseRecordTextWithoutAvatar(((C1401810mTQ) NewMomentBrowseRecordBarConfig.LIZJ.getValue()).LIZIZ());
        } else if ((list != null && list.isEmpty()) || z) {
            setBrowseRecordTextWithoutAvatar(LIZ(j));
        } else {
            LIZJ(j, list);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    @Override // X.C114B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRefreshResult(java.lang.String r12, final java.util.List<com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem> r13, final long r14, boolean r16, boolean r17, long r18, final long r20, int r22, java.lang.Integer r23) {
        /*
            r11 = this;
            java.lang.String r0 = "list"
            r6 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5 = r11
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.a
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.getAid()
        Lf:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r0)
            if (r0 != 0) goto L18
            return
        L16:
            r0 = 0
            goto Lf
        L18:
            r1 = -1
            r7 = r20
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            r9 = r14
            if (r0 != 0) goto L2f
            r5.LIZIZ()
        L24:
            com.ss.android.ugc.aweme.closefriends.browse.MomentBrowseWithoutScopeView$bindRecordView$1 r4 = new com.ss.android.ugc.aweme.closefriends.browse.MomentBrowseWithoutScopeView$bindRecordView$1
            r4.<init>()
            r0 = 500(0x1f4, double:2.47E-321)
            com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt.onDebounceClick(r0, r5, r4)
            return
        L2f:
            r3 = 0
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 != 0) goto L4a
            com.ss.android.ugc.aweme.closefriends.browse.NewMomentBrowseRecordBarConfig r0 = com.ss.android.ugc.aweme.closefriends.browse.NewMomentBrowseRecordBarConfig.LIZ
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.closefriends.browse.NewMomentBrowseRecordBarConfig.LIZJ
            java.lang.Object r0 = r0.getValue()
            X.0mTQ r0 = (X.C1401810mTQ) r0
            java.lang.String r0 = r0.LIZIZ()
            r5.setBrowseRecordTextWithoutAvatar(r0)
            goto L24
        L4a:
            r1 = 1
            boolean r0 = r6.isEmpty()
            if (r0 == r1) goto L6b
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            if (r0 == 0) goto L5b
            long r3 = r0.longValue()
        L5b:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.DAYS
            r0 = 30
            long r1 = r2.toSeconds(r0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L6b
            r5.LIZJ(r7, r6)
            goto L24
        L6b:
            java.lang.String r0 = LIZ(r7)
            r5.setBrowseRecordTextWithoutAvatar(r0)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.browse.MomentBrowseWithoutScopeView.onRefreshResult(java.lang.String, java.util.List, long, boolean, boolean, long, long, int, java.lang.Integer):void");
    }
}
