package com.ss.android.ugc.aweme.poi.photodraweeview.indicator;

import X.AnonymousClass1664;
import X.C0XNL;
import X.C1015900cQz;
import X.C165W;
import X.C16GV;
import X.C207595165e;
import X.C20787816Gb;
import X.C20788216Gf;
import X.C790550Ut0;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.EventType;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiCoinLabel;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoPreviewModel;
import com.ss.android.ugc.aweme.poi.preview.uilayer.LynxUILayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiPreviewFlexibleDecorateView extends C16GV implements AnonymousClass1664 {
    public C20787816Gb k;
    public TransitionPagerAdapter<?> l;

    /* renamed from: m, reason: collision with root package name */
    public C790550Ut0 f11729m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiPreviewFlexibleDecorateView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C16GV, com.bytedance.photodraweeview.IIndicatorView
    public final void Ey(TransitionPagerAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.l = null;
    }

    @Override // X.C16GV, com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
        C790550Ut0 c790550Ut0;
        super.onTransitionBegin(i);
        if (i == 0 && (c790550Ut0 = this.f11729m) != null) {
            c790550Ut0.LIZ("animation_start");
        }
    }

    @Override // X.C16GV, com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
        super.onTransitionEnd(i);
        if (i == 0) {
            C790550Ut0 c790550Ut0 = this.f11729m;
            if (c790550Ut0 != null) {
                c790550Ut0.LIZ("animation_end");
            }
            C790550Ut0 c790550Ut02 = this.f11729m;
            if (c790550Ut02 != null) {
                c790550Ut02.LIZIZ();
            }
        }
    }

    @Override // X.C16GV, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.PoiPreviewFlexibleDecorateView", "com_ss_android_ugc_aweme_poi_photodraweeview_indicator_PoiPreviewFlexibleDecorateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AnonymousClass1664
    public final void LIZIZ(int i) {
        int size;
        PoiBundle poiBundle;
        String str;
        Integer numValueOf;
        String str2;
        String str3;
        String str4;
        PhotoData photoData;
        EventType eventType;
        AlbumPageInfo albumPageInfo;
        List<PhotoData> photoData2;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        String str5;
        AlbumPageInfo albumPageInfo2;
        List<PhotoData> photoData3;
        C20787816Gb c20787816Gb = this.k;
        if (c20787816Gb != null && (albumPageInfo2 = c20787816Gb.LIZJ) != null && (photoData3 = albumPageInfo2.getPhotoData()) != null) {
            size = photoData3.size();
        } else {
            size = 0;
        }
        if (i >= size) {
            return;
        }
        C20787816Gb c20787816Gb2 = this.k;
        C1015900cQz c1015900cQz = null;
        if (c20787816Gb2 != null) {
            poiBundle = c20787816Gb2.LJFF;
        } else {
            poiBundle = null;
        }
        if (c20787816Gb2 != null && c20787816Gb2.LIZIZ == 1) {
            str = "album_page";
        } else {
            str = "poi_page";
        }
        if (c20787816Gb2 != null && (map3 = c20787816Gb2.LJIIIZ) != null && (str5 = map3.get("tab_order")) != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(str5));
        } else {
            numValueOf = null;
        }
        C20787816Gb c20787816Gb3 = this.k;
        if (c20787816Gb3 != null && (map2 = c20787816Gb3.LJIIIZ) != null) {
            str2 = map2.get("tab_name");
        } else {
            str2 = null;
        }
        C20787816Gb c20787816Gb4 = this.k;
        if (c20787816Gb4 != null && c20787816Gb4.LIZIZ == 1) {
            str3 = "slide_album_pic";
        } else {
            str3 = "slide_pic";
        }
        if (c20787816Gb4 != null && (map = c20787816Gb4.LJIIIZ) != null) {
            str4 = map.get("75_full_flag");
        } else {
            str4 = null;
        }
        C20787816Gb c20787816Gb5 = this.k;
        if (c20787816Gb5 != null && (albumPageInfo = c20787816Gb5.LIZJ) != null && (photoData2 = albumPageInfo.getPhotoData()) != null) {
            photoData = photoData2.get(i);
        } else {
            photoData = null;
        }
        C20787816Gb c20787816Gb6 = this.k;
        if (c20787816Gb6 != null) {
            c1015900cQz = c20787816Gb6.LJI;
            eventType = c20787816Gb6.LJII;
        } else {
            eventType = null;
        }
        C20788216Gf.LJI(poiBundle, numValueOf, str2, i, photoData, str, str3, 0, str4, null, c1015900cQz, eventType, null, new ALambdaS926S0100000_42(this, 409), 9856);
        LJFF(i);
    }

    public final void LJFF(int i) {
        PhotoData photoData;
        PoiBundle poiBundle;
        int iIntValue;
        String str;
        Integer numValueOf;
        String str2;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        String str3;
        HashMap<String, String> map3;
        HashMap<String, String> map4;
        String str4;
        Integer intOrNull;
        AlbumPageInfo albumPageInfo;
        List<PhotoData> photoData2;
        C20787816Gb c20787816Gb = this.k;
        String str5 = null;
        if (c20787816Gb != null && (albumPageInfo = c20787816Gb.LIZJ) != null && (photoData2 = albumPageInfo.getPhotoData()) != null) {
            photoData = photoData2.get(i);
        } else {
            photoData = null;
        }
        C20787816Gb c20787816Gb2 = this.k;
        if (c20787816Gb2 != null) {
            poiBundle = c20787816Gb2.LJFF;
        } else {
            poiBundle = null;
        }
        if (c20787816Gb2 != null && (map4 = c20787816Gb2.LJIIIZ) != null && (str4 = map4.get("poi_pic_mode")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str4)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        C20787816Gb c20787816Gb3 = this.k;
        if (c20787816Gb3 != null && (map3 = c20787816Gb3.LJIIIZ) != null) {
            str = map3.get("tab_name");
        } else {
            str = null;
        }
        C20787816Gb c20787816Gb4 = this.k;
        if (c20787816Gb4 != null && (map2 = c20787816Gb4.LJIIIZ) != null && (str3 = map2.get("tab_order")) != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(str3));
        } else {
            numValueOf = null;
        }
        C20787816Gb c20787816Gb5 = this.k;
        if (c20787816Gb5 != null && (map = c20787816Gb5.LJIIIZ) != null) {
            str5 = map.get("75_full_flag");
        }
        C20787816Gb c20787816Gb6 = this.k;
        if (c20787816Gb6 != null && c20787816Gb6.LIZIZ == 1) {
            str2 = "album_page";
        } else {
            str2 = "poi_page";
        }
        C20788216Gf.LJII(poiBundle, "pic_inner_page", iIntValue, i, photoData, str, numValueOf, str5, str2, null, new ALambdaS926S0100000_42(this, 406), 3584);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c0  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(X.C20788016Gd r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.photodraweeview.indicator.PoiPreviewFlexibleDecorateView.onEvent(X.16Gd):void");
    }

    @Override // X.C16GV, com.bytedance.photodraweeview.IIndicatorView
    public final void Gp(int i, TransitionPagerAdapter<?> adapter) {
        C165W c165w;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.l = adapter;
        if ((adapter instanceof C165W) && (c165w = (C165W) adapter) != null) {
            c165w.u = new ALambdaS926S0100000_42(this, 408);
        }
    }

    @Override // X.C16GV, com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i, boolean z) {
        List<C207595165e> list;
        PoiBundle poiBundle;
        String str;
        AlbumPageInfo albumPageInfo;
        List<PhotoData> photoData;
        C20787816Gb c20787816Gb;
        AlbumPageModel albumPageModel;
        super.onPageSelected(i, z);
        C20787816Gb c20787816Gb2 = this.k;
        final boolean z2 = true;
        final boolean z3 = false;
        if (c20787816Gb2 != null && c20787816Gb2.LIZIZ == 1 && (poiBundle = c20787816Gb2.LJFF) != null && (str = c20787816Gb2.LIZLLL) != null && (albumPageInfo = c20787816Gb2.LIZJ) != null && (photoData = albumPageInfo.getPhotoData()) != null && Intrinsics.areEqual(albumPageInfo.getHasMore(), Boolean.TRUE) && i > photoData.size() - 4 && (c20787816Gb = this.k) != null && (albumPageModel = c20787816Gb.LJIIJ) != null) {
            String poiId = poiBundle.poiId;
            Intrinsics.checkNotNullExpressionValue(poiId, "poiId");
            String backendType = poiBundle.backendType;
            Intrinsics.checkNotNullExpressionValue(backendType, "backendType");
            albumPageModel.LIZ(str, albumPageInfo, poiId, backendType);
        }
        C20787816Gb c20787816Gb3 = this.k;
        if (c20787816Gb3 != null && (list = c20787816Gb3.LIZ) != null && i >= 0 && i < list.size()) {
            if (list.get(i).LIZ == 3) {
                this.c = false;
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.16GX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL;
                        IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL2;
                        if (z3) {
                            LynxUILayer lynxUILayer = this.e;
                            if (lynxUILayer != null && (iPoiLynxKitDelegateLIZLLL2 = lynxUILayer.LIZLLL()) != null) {
                                iPoiLynxKitDelegateLIZLLL2.onShow();
                                View viewRealView = iPoiLynxKitDelegateLIZLLL2.realView();
                                if (viewRealView != null) {
                                    viewRealView.setVisibility(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        LynxUILayer lynxUILayer2 = this.e;
                        if (lynxUILayer2 == null || (iPoiLynxKitDelegateLIZLLL = lynxUILayer2.LIZLLL()) == null) {
                            return;
                        }
                        iPoiLynxKitDelegateLIZLLL.onHide();
                        View viewRealView2 = iPoiLynxKitDelegateLIZLLL.realView();
                        if (viewRealView2 == null) {
                            return;
                        }
                        viewRealView2.setVisibility(8);
                    }
                });
            } else {
                this.c = true;
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.16GX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL;
                        IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL2;
                        if (z2) {
                            LynxUILayer lynxUILayer = this.e;
                            if (lynxUILayer != null && (iPoiLynxKitDelegateLIZLLL2 = lynxUILayer.LIZLLL()) != null) {
                                iPoiLynxKitDelegateLIZLLL2.onShow();
                                View viewRealView = iPoiLynxKitDelegateLIZLLL2.realView();
                                if (viewRealView != null) {
                                    viewRealView.setVisibility(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        LynxUILayer lynxUILayer2 = this.e;
                        if (lynxUILayer2 == null || (iPoiLynxKitDelegateLIZLLL = lynxUILayer2.LIZLLL()) == null) {
                            return;
                        }
                        iPoiLynxKitDelegateLIZLLL.onHide();
                        View viewRealView2 = iPoiLynxKitDelegateLIZLLL.realView();
                        if (viewRealView2 == null) {
                            return;
                        }
                        viewRealView2.setVisibility(8);
                    }
                });
            }
        }
    }

    @Override // X.C16GV
    public final void LIZLLL(PhotoPreviewModel model, C20787816Gb data, PoiPreviewDialog poiPreviewDialog) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(data, "data");
        LIZJ(model, poiPreviewDialog);
        this.k = data;
        this.f11729m = data.LJIIIIZZ;
        poiPreviewDialog.setOnPoiPageSelectedListener(this);
        if (data.LIZIZ == 0) {
            LJFF(data.LJIILIIL);
        }
        PoiCoinLabel poiCoinLabel = data.LJIILJJIL;
        if (poiCoinLabel != null) {
            getLynxCommonData().put("coin_label", poiCoinLabel);
        }
    }
}
