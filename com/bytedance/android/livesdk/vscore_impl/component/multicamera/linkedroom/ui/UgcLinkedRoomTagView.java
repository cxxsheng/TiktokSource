package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui;

import X.AnonymousClass0701;
import X.C07JV;
import X.C0XNL;
import X.C1621630sBy;
import X.C1883907Ji;
import X.C1884307Jm;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class UgcLinkedRoomTagView extends FrameLayout {
    public final ViewGroup a;
    public final TextView b;
    public final HSImageView c;
    public final ViewGroup d;
    public final TextView e;
    public final View f;
    public final View g;
    public final View h;
    public DataCenter i;
    public IRoom j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f6920m;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Style {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Style[] $VALUES;
        public static final Style ENTRANCE_WITHOUT_TITLE;
        public static final Style ENTRANCE_WITH_TITLE;

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        static {
            Style style = new Style("ENTRANCE_WITH_TITLE", 0);
            ENTRANCE_WITH_TITLE = style;
            Style style2 = new Style("ENTRANCE_WITHOUT_TITLE", 1);
            ENTRANCE_WITHOUT_TITLE = style2;
            Style[] styleArr = {style, style2};
            $VALUES = styleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr);
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public Style(String str, int i) {
        }
    }

    private final String getDefaultText() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119fbf);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    private final int getIconMarginLeft() {
        if (PadConfigUtils.LIZJ()) {
            return UtilityKotlinExtentionsKt.LJIIJ(22);
        }
        return UtilityKotlinExtentionsKt.LJIIJ(12);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.mul100.lin43.ui.UgcLinkedRoomTagView", "com_bytedance_android_livesdk_vscore_impl_component_multicamera_linkedroom_ui_UgcLinkedRoomTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(DataCenter dataCenter) {
        IRoom iRoomRoom;
        Style style;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        VSLinkedRoomInfo vSLinkedRoomInfo;
        List<VSLinkedRoomNode> rooms;
        VSLinkedRoomNode vSLinkedRoomNode;
        String defaultText;
        EpisodeExtraInfo episodeExtraInfoLIZ2;
        VSLinkedRoomInfo vSLinkedRoomInfo2;
        String title;
        EpisodeExtraInfo episodeExtraInfoLIZ3;
        VSLinkedRoomInfo vSLinkedRoomInfo3;
        EpisodeExtraInfo episodeExtraInfoLIZ4;
        VSLinkedRoomInfo vSLinkedRoomInfo4;
        String projectName;
        EpisodeExtraInfo episodeExtraInfoLIZ5;
        VSLinkedRoomInfo vSLinkedRoomInfo5;
        this.i = dataCenter;
        IImageModel avatarMedium = null;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI != null) {
            iRoomRoom = c07jvLJIJI.room();
        } else {
            iRoomRoom = null;
        }
        this.j = iRoomRoom;
        if (iRoomRoom != null && (episodeExtraInfoLIZ4 = C1883907Ji.LIZ(iRoomRoom)) != null && (vSLinkedRoomInfo4 = episodeExtraInfoLIZ4.vsLinkedRoomInfo) != null && (projectName = vSLinkedRoomInfo4.getProjectName()) != null && projectName.length() > 0 && (episodeExtraInfoLIZ5 = C1883907Ji.LIZ(iRoomRoom)) != null && (vSLinkedRoomInfo5 = episodeExtraInfoLIZ5.vsLinkedRoomInfo) != null && Intrinsics.areEqual(vSLinkedRoomInfo5.isMainRoom(), Boolean.FALSE)) {
            style = Style.ENTRANCE_WITH_TITLE;
        } else {
            style = Style.ENTRANCE_WITHOUT_TITLE;
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJIL(viewGroup);
        }
        int i = C1884307Jm.LIZ[style.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ViewGroup viewGroup2 = this.a;
                if (viewGroup2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
                }
                View view = this.g;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIL(view);
                }
                View view2 = this.h;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view2);
                }
                TextView textView = this.e;
                if (textView != null) {
                    textView.setMaxEms(4);
                }
                TextView textView2 = this.e;
                if (textView2 != null) {
                    textView2.setTextSize(1, 13.0f);
                }
                View view3 = this.f;
                if (view3 != null) {
                    view3.setBackgroundResource(R.drawable.__res_0x7f0862e9);
                }
                ViewGroup viewGroup3 = this.d;
                if (viewGroup3 != null) {
                    LayoutParamExtensionsKt.LJIILL(viewGroup3, -1);
                }
                ViewGroup viewGroup4 = this.d;
                if (viewGroup4 != null) {
                    viewGroup4.setPadding(UtilityKotlinExtentionsKt.LJIIJ(12), 0, 0, 0);
                }
                TextView textView3 = this.e;
                if (textView3 != null) {
                    textView3.setTypeface(Typeface.DEFAULT_BOLD);
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            ViewGroup viewGroup5 = this.a;
            if (viewGroup5 != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup5);
            }
            View view4 = this.g;
            if (view4 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view4);
            }
            TextView textView4 = this.b;
            if (textView4 != null) {
                IRoom iRoom = this.j;
                if (iRoom == null || (episodeExtraInfoLIZ2 = C1883907Ji.LIZ(iRoom)) == null || (vSLinkedRoomInfo2 = episodeExtraInfoLIZ2.vsLinkedRoomInfo) == null || (defaultText = vSLinkedRoomInfo2.getProjectName()) == null) {
                    defaultText = getDefaultText();
                }
                textView4.setText(defaultText);
            }
            HSImageView hSImageView = this.c;
            if (hSImageView != null) {
                LayoutParamExtensionsKt.LJIIL(hSImageView, getIconMarginLeft());
            }
            ViewGroup viewGroup6 = this.d;
            if (viewGroup6 != null) {
                LayoutParamExtensionsKt.LJIILL(viewGroup6, this.k);
            }
            ViewGroup viewGroup7 = this.d;
            if (viewGroup7 != null) {
                viewGroup7.setPadding(UtilityKotlinExtentionsKt.LJIIJ(10), 0, UtilityKotlinExtentionsKt.LJIIJ(10), 0);
            }
            TextView textView5 = this.e;
            if (textView5 != null) {
                textView5.setTextSize(1, 12.0f);
            }
            View view5 = this.f;
            if (view5 != null) {
                LayoutParamExtensionsKt.LJIILL(view5, this.k);
            }
            View view6 = this.h;
            if (view6 != null) {
                UtilityKotlinExtentionsKt.LJIL(view6);
            }
            IRoom iRoom2 = this.j;
            if (iRoom2 != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoom2)) != null && (vSLinkedRoomInfo = episodeExtraInfoLIZ.vsLinkedRoomInfo) != null && (rooms = vSLinkedRoomInfo.getRooms()) != null && (vSLinkedRoomNode = rooms.get(0)) != null) {
                HSImageView hSImageView2 = this.c;
                IBaseUser owner = vSLinkedRoomNode.getOwner();
                if (owner != null) {
                    avatarMedium = owner.getAvatarMedium();
                }
                ImageLoader.LIZ(hSImageView2, avatarMedium, UtilityKotlinExtentionsKt.LJIIJ(33), UtilityKotlinExtentionsKt.LJIIJ(33));
            }
            View view7 = this.f;
            if (view7 != null) {
                view7.setBackgroundResource(R.drawable.__res_0x7f0862ea);
            }
        }
        IRoom iRoom3 = this.j;
        if (iRoom3 == null || (episodeExtraInfoLIZ3 = C1883907Ji.LIZ(iRoom3)) == null || (vSLinkedRoomInfo3 = episodeExtraInfoLIZ3.vsLinkedRoomInfo) == null || (title = vSLinkedRoomInfo3.getTitle()) == null) {
            title = "";
        }
        TextView textView6 = this.e;
        if (textView6 != null) {
            if (title.length() == 0) {
                title = "相关直播";
            }
            textView6.setText(title);
        }
        AnonymousClass0701.LJJIFFI().LJII(this.l, this.i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UgcLinkedRoomTagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = UtilityKotlinExtentionsKt.LJIIJ(108);
        this.l = UtilityKotlinExtentionsKt.LJIIJ(36);
        this.f6920m = new CompositeDisposable();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d436d, this);
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vx1);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v02);
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0my_res_0x7f0aad6e);
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oxb);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oxe);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ow__res_0x7f0a6371);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oxd);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a3_);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oxc);
        if (Build.VERSION.SDK_INT > 26) {
            setFocusable(1);
        }
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.07Rh
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setContentDescription(C1883707Jg.LJI(this.a.j));
                info.setClassName("android.widget.Button");
            }
        });
    }
}
