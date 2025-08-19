package com.bytedance.android.livesdk.widget;

import X.C048B;
import X.C063P;
import X.C0ZL5;
import X.C1633706Lc;
import X.C1776706qo;
import X.C2359291HGy;
import X.C270180Abd;
import X.C280530AsK;
import X.InterfaceC1573905zC;
import Y.AConsumerS91S0100000_3;
import android.graphics.Rect;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class MagicGestureActivityAudienceWidget extends LiveRecyclableWidget implements InterfaceC1573905zC {
    public Rect a;
    public C048B b;
    public GestureDetectLayout c;
    public Room d;
    public String f;
    public Disposable g;
    public final C1776706qo e = new C1776706qo();
    public final boolean h = C0ZL5.LIZIZ();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        C063P.LIZLLL(getComponentContext(), InterfaceC1573905zC.class);
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void Ig() {
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = Observable.timer(6000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 954), 625), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(549), 625));
    }

    public final void Lg() {
        if (new SSettingKey<Boolean>() { // from class: X.06qp
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            C048B c048b = this.b;
            if (c048b != null) {
                c048b.a = this.a;
                ViewParent parent = null;
                if (c048b != null && c048b.getParent() != null) {
                    C048B c048b2 = this.b;
                    if (c048b2 != null) {
                        parent = c048b2.getParent();
                    }
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.b);
                }
            }
            GestureDetectLayout gestureDetectLayout = this.c;
            if (gestureDetectLayout != null) {
                gestureDetectLayout.addView(this.b);
            }
        }
    }

    @Override // X.InterfaceC1573905zC
    public final void Ur0() {
        ALogger.e("MagicGestureActivityAudienceWidget", "magicActivity is running ");
        int i = this.e.LIZIZ;
        if (i == 1 || i == 2) {
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                liveService.handleSchema(getContext(), Uri.parse(this.e.LIZ));
            }
            Kg("livesdk_activity_gesture_click");
        }
        GestureDetectLayout gestureDetectLayout = this.c;
        if (gestureDetectLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(gestureDetectLayout, this.b);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.b = new C048B(getContext());
    }

    @Override // X.InterfaceC1573905zC
    public final boolean oB(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Rect rect = this.a;
        if (rect != null) {
            return rect.contains((int) e.getX(), (int) e.getY());
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1633706Lc.LIZJ(this);
        if (C063P.LIZIZ(getComponentContext())) {
            C063P.LIZJ(getComponentContext(), InterfaceC1573905zC.class, this);
        }
    }

    public final void Kg(String str) {
        String idString;
        IUser iUserAuthor;
        HashMap map = new HashMap();
        map.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        Room room = this.d;
        Long lValueOf = null;
        if (room != null && (iUserAuthor = room.author()) != null) {
            idString = iUserAuthor.getIdString();
        } else {
            idString = null;
        }
        map.put("anchor_id", idString);
        Room room2 = this.d;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        }
        map.put("room_id", String.valueOf(lValueOf));
        map.put("gesture_id", this.e.LJFF);
        C2359291HGy.LIZLLL().sendLog(str, map, new Object[0]);
    }

    public final void Jg(JSONObject jSONObject, GestureDetectLayout gestureDetectLayout, Room room) {
        C1776706qo c1776706qo = this.e;
        String strOptString = jSONObject.optString("effect_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        c1776706qo.getClass();
        c1776706qo.LJFF = strOptString;
        this.e.LIZIZ = jSONObject.optInt("action_type");
        C1776706qo c1776706qo2 = this.e;
        String strOptString2 = jSONObject.optString("action_schema");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        c1776706qo2.getClass();
        c1776706qo2.LIZ = strOptString2;
        this.e.LIZJ = jSONObject.optDouble("point_x", 0.0d);
        this.e.LIZLLL = jSONObject.optDouble("point_y", 0.0d);
        this.e.LJ = jSONObject.optInt("radius", 0);
        C1776706qo c1776706qo3 = this.e;
        String uidStrFromJSONObject = UserIdCompat.Companion.readUidStrFromJSONObject("anchor_id", "0", jSONObject);
        c1776706qo3.getClass();
        Intrinsics.checkNotNullParameter(uidStrFromJSONObject, "<set-?>");
        c1776706qo3.LJI = uidStrFromJSONObject;
        this.c = gestureDetectLayout;
        this.d = room;
    }

    @Override // X.InterfaceC1573905zC
    public final void pp(String sei, GestureDetectLayout gestureDetectLayout, Room room) {
        JSONObject jSONObjectOptJSONObject;
        int videoWidth;
        int videoHeight;
        int iLIZ;
        int iIntValue;
        int i;
        int i2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(sei, "sei");
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        Intrinsics.checkNotNullParameter(room, "room");
        try {
            Integer numValueOf2 = null;
            int i3 = 0;
            if ((!this.h || StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "magic_gesture_activity_sei", false, 2, (Object) null)) && (jSONObjectOptJSONObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(sei).optJSONObject("magic_gesture_activity_sei")) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("seiData:");
                sb.append(sei);
                ALogger.e("MagicGestureActivityAudienceWidget", StringBuilderCache.release(sb));
                Jg(jSONObjectOptJSONObject, gestureDetectLayout, room);
                if (C280530AsK.LIZIZ(room.getOwnerUserIdString()) && Intrinsics.areEqual(room.getOwnerUserIdString(), this.e.LJI)) {
                    if (jSONObjectOptJSONObject.optInt("status") == 1) {
                        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("linkMode:");
                        sb2.append(linkMode);
                        ALogger.e("MagicGestureActivityAudienceWidget", StringBuilderCache.release(sb2));
                        if (C270180Abd.LIZ(linkMode, 4) || (C270180Abd.LIZ(linkMode, 64) && ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LIZIZ() == 2)) {
                            if (C270180Abd.LIZ(linkMode, 4)) {
                                videoWidth = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().Bc().LIZIZ;
                                videoHeight = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().Bc().LIZJ;
                                iLIZ = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().Bc().LIZ;
                            } else {
                                videoWidth = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LJIIJ().getVideoWidth();
                                videoHeight = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LJIIJ().getVideoHeight();
                                iLIZ = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LJIIJ().LIZ();
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("pkTopY: ");
                            sb3.append(iLIZ);
                            ALogger.e("MagicGestureActivityAudienceWidget", StringBuilderCache.release(sb3));
                            C1776706qo c1776706qo = this.e;
                            iIntValue = (int) (videoWidth * c1776706qo.LIZJ);
                            i = iLIZ + ((int) (videoHeight * c1776706qo.LIZLLL));
                            int i4 = c1776706qo.LJ;
                            i3 = i4 / 2;
                            i2 = i4 / 2;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("连麦情况下：pointX：");
                            sb4.append(iIntValue);
                            sb4.append(" pointY：");
                            sb4.append(i);
                            sb4.append("radiusX： ");
                            sb4.append(i3);
                            sb4.append("radiusY： ");
                            sb4.append(i2);
                            ALogger.e("MagicGestureActivityAudienceWidget", StringBuilderCache.release(sb4));
                        } else {
                            if (linkMode == 0 || C270180Abd.LIZ(linkMode, 2)) {
                                GestureDetectLayout gestureDetectLayout2 = this.c;
                                if (gestureDetectLayout2 != null) {
                                    numValueOf = Integer.valueOf(gestureDetectLayout2.getWidth());
                                } else {
                                    numValueOf = null;
                                }
                                Intrinsics.checkNotNull(numValueOf);
                                iIntValue = (int) (numValueOf.intValue() * this.e.LIZJ);
                                GestureDetectLayout gestureDetectLayout3 = this.c;
                                if (gestureDetectLayout3 != null) {
                                    numValueOf2 = Integer.valueOf(gestureDetectLayout3.getHeight());
                                }
                                Intrinsics.checkNotNull(numValueOf2);
                                double dIntValue = numValueOf2.intValue();
                                C1776706qo c1776706qo2 = this.e;
                                i = (int) (dIntValue * c1776706qo2.LIZLLL);
                                i3 = c1776706qo2.LJ;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("单人情况下： mPointX：");
                                sb5.append(iIntValue);
                                sb5.append("mPointY：");
                                sb5.append(i);
                                sb5.append("mRadius： ");
                                sb5.append(this.e.LJ);
                                ALogger.e("MagicGestureActivityAudienceWidget", StringBuilderCache.release(sb5));
                            } else {
                                iIntValue = 0;
                                i = 0;
                            }
                            i2 = i3;
                        }
                        this.a = new Rect(iIntValue - i3, i - i2, iIntValue + i3, i + i2);
                        Lg();
                        if (Intrinsics.areEqual(this.e.LJFF, this.f)) {
                            return;
                        }
                        this.f = this.e.LJFF;
                        Ig();
                        Kg("livesdk_activity_gesture_show");
                        return;
                    }
                    ALogger.e("MagicGestureActivityAudienceWidget", "magic status is 0, clear click rect");
                    Disposable disposable = this.g;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    ALogger.e("MagicGestureActivityAudienceWidget", "clearMagicClickRect is running ");
                    this.a = null;
                    this.f = null;
                    GestureDetectLayout gestureDetectLayout4 = this.c;
                    if (gestureDetectLayout4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(gestureDetectLayout4, this.b);
                        return;
                    }
                    return;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("processMagicData room.ownerUserId ");
                sb6.append(room.getOwnerUserIdString());
                sb6.append("，mMagicGestureData.anchorId ");
                sb6.append(this.e.LJI);
                ALogger.e("MagicGestureActivityAudienceWidget", StringBuilderCache.release(sb6));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.mag4", "prmagd", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("MagicGestureActivityAudienceWidget", e);
        }
    }
}
