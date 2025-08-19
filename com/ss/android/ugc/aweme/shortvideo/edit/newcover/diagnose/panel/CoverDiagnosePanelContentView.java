package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel;

import X.C04G0;
import X.C0O5U;
import X.C0O5V;
import X.C0XNL;
import X.C1108604Fd;
import X.C617860O5d;
import X.C617940O5l;
import X.C617950O5m;
import X.C749360TKx;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.poi.model.UrlStruct;
import com.ss.android.ugc.aweme.port.in.IDiagnoseVideoDownloadService;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.RemoteMediaData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditVideoDownloadImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.ugc.aweme.EditAwemeBarInfo;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.PitayaRedPacketStruct;
import com.ss.ugc.aweme.VideoTagStruct;
import com.ss.ugc.aweme.creative.CoverClipParams;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS57S2100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes44.dex */
public final class CoverDiagnosePanelContentView extends ConstraintLayout {
    public String A;
    public int B;
    public String C;
    public boolean D;
    public final Context a;
    public final LifecycleCoroutineScope b;
    public final boolean c;
    public final String d;
    public final Aweme e;
    public final long f;
    public final Long g;
    public final String h;
    public final boolean i;
    public final String j;
    public final Function0<Unit> k;
    public final BasicPanelDefaultHeader l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f12440m;
    public NestedScrollView n;
    public ConstraintLayout o;
    public ConstraintLayout p;
    public View q;
    public CoverClipParams r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public GenerateCoverDiagnoseWithHelper f12441t;
    public C617950O5m u;
    public CoverDiagnoseResult v;
    public LifecycleCoroutineScope w;
    public boolean x;
    public String y;
    public int z;

    public CoverDiagnosePanelContentView() {
        throw null;
    }

    private final List<String> getRecyclerviewImageUrls() {
        C617940O5l c617940O5lLJIIIZ;
        List<String> listLIZ;
        C617940O5l c617940O5lLJIIIZ2;
        List<String> listLIZIZ;
        if (this.x) {
            C617950O5m c617950O5m = this.u;
            if (c617950O5m == null || (c617940O5lLJIIIZ2 = c617950O5m.LJIIIZ()) == null || (listLIZIZ = c617940O5lLJIIIZ2.LIZIZ()) == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return listLIZIZ;
        }
        C617950O5m c617950O5m2 = this.u;
        if (c617950O5m2 != null && (c617940O5lLJIIIZ = c617950O5m2.LJIIIZ()) != null && (listLIZ = c617940O5lLJIIIZ.LIZ()) != null) {
            return listLIZ;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    private final String getResultMob() {
        Integer numLIZIZ;
        Integer numLJIIIIZZ;
        C617950O5m c617950O5m = this.u;
        boolean z = false;
        if (c617950O5m != null && (numLJIIIIZZ = c617950O5m.LJIIIIZZ()) != null && numLJIIIIZZ.intValue() == 0) {
            z = true;
        }
        C617950O5m c617950O5m2 = this.u;
        if (c617950O5m2 != null) {
            numLIZIZ = c617950O5m2.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        if (!z) {
            return "fail";
        }
        if (numLIZIZ != null) {
            if (numLIZIZ.intValue() == 0) {
                return "average";
            }
            if (numLIZIZ.intValue() == 1) {
                return "low";
            }
            return "high";
        }
        return "high";
    }

    public final void P1() {
        LifecycleCoroutineScope lifecycleScope;
        LifecycleOwner lifecycleOwner;
        this.f12441t = new GenerateCoverDiagnoseWithHelper();
        Object obj = this.a;
        if (obj instanceof LifecycleOwner) {
            if ((obj instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) obj) != null) {
                lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
            } else {
                lifecycleScope = null;
            }
            this.w = lifecycleScope;
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = this.w;
        if (lifecycleCoroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, null, null, new CoverDiagnosePanelContentView$pollQualityResponse$1(this, null), 3, null);
    }

    public final CoverDiagnoseResult getInitialDiagnoseState() {
        Integer numLIZIZ;
        Integer numLJIIIIZZ;
        C617950O5m c617950O5m = this.u;
        if (c617950O5m != null) {
            numLIZIZ = c617950O5m.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        C617950O5m c617950O5m2 = this.u;
        if (c617950O5m2 != null && (numLJIIIIZZ = c617950O5m2.LJIIIIZZ()) != null && numLJIIIIZZ.intValue() == 0) {
            if (numLIZIZ != null) {
                if (numLIZIZ.intValue() == 0) {
                    return CoverDiagnoseResult.AVERAGE_QUALITY;
                }
                if (numLIZIZ.intValue() == 1) {
                    return CoverDiagnoseResult.POOR_QUALITY;
                }
            }
            return CoverDiagnoseResult.EXCELLENT_QUALITY;
        }
        return CoverDiagnoseResult.FAILED;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I1() {
        /*
            r11 = this;
            boolean r0 = r11.x
            if (r0 == 0) goto L4f
            java.lang.String r0 = "portrait"
        L6:
            r11.y = r0
            boolean r0 = r11.c
            r0 = r0 ^ 1
            r11.z = r0
            java.lang.String r0 = r11.getResultMob()
            r11.A = r0
            X.0O5m r0 = r11.u
            if (r0 == 0) goto L4d
            java.util.List r0 = r0.LJI()
            if (r0 == 0) goto L4d
            int r0 = r0.size()
        L22:
            r11.B = r0
            X.0O5m r0 = r11.u
            if (r0 == 0) goto L62
            java.util.List r0 = r0.LJI()
            if (r0 == 0) goto L62
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r0.iterator()
        L37:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r0 = r1.next()
            X.0O5e r0 = (X.C617870O5e) r0
            java.lang.String r0 = r0.LIZIZ()
            if (r0 == 0) goto L37
            r2.add(r0)
            goto L37
        L4d:
            r0 = 0
            goto L22
        L4f:
            java.lang.String r0 = "landscape"
            goto L6
        L52:
            java.lang.String r3 = ","
            r4 = 0
            r6 = 0
            r9 = 62
            r5 = r4
            r7 = r4
            r8 = r4
            r10 = r4
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 != 0) goto L64
        L62:
            java.lang.String r0 = ""
        L64:
            r11.C = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView.I1():void");
    }

    public final void Q1() {
        String str;
        UrlStruct urlStructLIZJ;
        List<String> urlList;
        C1108604Fd c1108604Fd = new C1108604Fd(this.a, this.x);
        if (this.c) {
            C617950O5m c617950O5m = this.u;
            if (c617950O5m == null || (urlStructLIZJ = c617950O5m.LIZJ()) == null || (urlList = urlStructLIZJ.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                str = "";
            }
            c1108604Fd.setImageWithUri(str);
        } else {
            c1108604Fd.setImageWithPath(C04G0.LIZIZ);
        }
        String string = c1108604Fd.getContext().getString(R.string.__res_0x7f111faf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1108604Fd.setTitle(string);
        String string2 = c1108604Fd.getContext().getString(R.string.__res_0x7f111fa9);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c1108604Fd.setSubtitle(string2);
        LinearLayout linearLayout = this.f12440m;
        if (linearLayout != null) {
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
            layoutParams.startToStart = 0;
            layoutParams.endToEnd = 0;
            layoutParams.bottomToBottom = 0;
            layoutParams.topToTop = 0;
            linearLayout.addView(c1108604Fd, layoutParams);
        }
    }

    public final void E1() {
        IDiagnoseVideoDownloadService iDiagnoseVideoDownloadServiceLIZJ;
        Activity activityLIZIZ;
        Aweme aweme;
        boolean z;
        RemoteMediaData.Video video;
        UrlModel cover;
        boolean z2;
        Integer numValueOf;
        String str;
        long j;
        String str2;
        VideoTagStruct videoTagStruct;
        VideoTagStruct videoTagStruct2;
        FlashMobInfoStruct flashMobInfoStruct;
        PitayaRedPacketStruct pitayaRedPacketStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        PitayaRedPacketStruct pitayaRedPacketStruct2;
        UrlModel downloadAddr;
        EditAwemeBarInfo editAwemeBarInfo;
        EditAwemeBarInfo editAwemeBarInfo2;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDiagnoseVideoDownloadService.class, false);
        if (serviceFromMap != null) {
            iDiagnoseVideoDownloadServiceLIZJ = (IDiagnoseVideoDownloadService) serviceFromMap;
        } else {
            iDiagnoseVideoDownloadServiceLIZJ = ReeditVideoDownloadImpl.LIZJ();
        }
        if (iDiagnoseVideoDownloadServiceLIZJ == null || (activityLIZIZ = IMExtensionsKt.LIZIZ(this.a)) == null || (aweme = this.e) == null) {
            return;
        }
        AwemeStatus status = aweme.getStatus();
        if (status != null && (editAwemeBarInfo2 = status.awemeEditInfo) != null && editAwemeBarInfo2.buttonStatus == 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = null;
        if (!z) {
            AwemeStatus status2 = this.e.getStatus();
            if (status2 != null && (editAwemeBarInfo = status2.awemeEditInfo) != null) {
                str3 = editAwemeBarInfo.buttonToast;
            }
            Context context = this.a;
            if (str3 == null) {
                str3 = "暂时无法修改";
            }
            CreativeStyleToastFactory.LIZJ(context, str3);
            return;
        }
        String aid = this.e.getAid();
        Video video2 = this.e.getVideo();
        if (video2 != null && (downloadAddr = video2.getDownloadAddr()) != null) {
            video = new RemoteMediaData.Video(downloadAddr);
        } else {
            video = null;
        }
        Video video3 = this.e.getVideo();
        if (video3 != null) {
            cover = video3.getCover();
        } else {
            cover = null;
        }
        Aweme aweme2 = this.e;
        int i = aweme2.publishWay;
        PaymentReeditData.Companion.getClass();
        PaymentReeditData paymentReeditDataLIZ = C749360TKx.LIZ(aweme2);
        AwemeStatus status3 = this.e.getStatus();
        if (status3 != null && status3.getExcludeStatus() > 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        InteractStickerStruct flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(this.e);
        if (flashMobSticker != null && (flashMobInfoStruct2 = flashMobSticker.flashMobInfo) != null && (pitayaRedPacketStruct2 = flashMobInfoStruct2.pitayaRedPacketInfo) != null) {
            numValueOf = Integer.valueOf(pitayaRedPacketStruct2.status);
        } else {
            numValueOf = null;
        }
        InteractStickerStruct flashMobSticker2 = InteractStickerStructExtKt.getFlashMobSticker(this.e);
        if (flashMobSticker2 != null && (flashMobInfoStruct = flashMobSticker2.flashMobInfo) != null && (pitayaRedPacketStruct = flashMobInfoStruct.pitayaRedPacketInfo) != null) {
            str = pitayaRedPacketStruct.id;
        } else {
            str = null;
        }
        List<VideoTagStruct> list = this.e.videoTag;
        if (list != null && (videoTagStruct2 = (VideoTagStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
            j = videoTagStruct2.tagId;
        } else {
            j = 0;
        }
        List<VideoTagStruct> list2 = this.e.videoTag;
        if (list2 == null || (videoTagStruct = (VideoTagStruct) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) == null || (str2 = videoTagStruct.tagName) == null) {
            str2 = "";
        }
        ReeditData reeditData = new ReeditData(aid, cover, video, z2, paymentReeditDataLIZ, i, numValueOf, str, null, false, false, Long.valueOf(j), str2, this.c, false, 16384);
        iDiagnoseVideoDownloadServiceLIZJ.setContext(activityLIZIZ);
        iDiagnoseVideoDownloadServiceLIZJ.LIZ(reeditData);
        iDiagnoseVideoDownloadServiceLIZJ.LIZIZ(this.d, null);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.dia1.pa.cov12", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_diagnose_panel_CoverDiagnosePanelContentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void H1(CoverDiagnoseResult coverDiagnoseResult) {
        boolean z;
        UrlStruct urlStructLIZJ;
        List<String> urlList;
        String str;
        String strLJ;
        C0O5V c0o5vLIZLLL;
        String strLIZ;
        String str2;
        UrlStruct urlStructLIZJ2;
        List<String> urlList2;
        UrlStruct urlStructLIZJ3;
        List<String> urlList3;
        String str3;
        UrlStruct urlStructLIZJ4;
        List<String> urlList4;
        String str4;
        Integer numLJIIIIZZ;
        C617950O5m c617950O5m = this.u;
        if (c617950O5m != null && (numLJIIIIZZ = c617950O5m.LJIIIIZZ()) != null && numLJIIIIZZ.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str5 = "";
        if (coverDiagnoseResult != CoverDiagnoseResult.FAILED && z && coverDiagnoseResult != null) {
            if (coverDiagnoseResult == CoverDiagnoseResult.POOR_QUALITY) {
                if (this.u != null) {
                    C617860O5d c617860O5d = new C617860O5d(this.a, this.u, this.x, this.c, this.d, this.f, getRecyclerviewImageUrls());
                    if (this.c) {
                        C617950O5m c617950O5m2 = this.u;
                        if (c617950O5m2 != null && (urlStructLIZJ4 = c617950O5m2.LIZJ()) != null && (urlList4 = urlStructLIZJ4.getUrlList()) != null && (str4 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList4)) != null) {
                            str5 = str4;
                        }
                        c617860O5d.setImageWithUri(str5);
                    } else {
                        c617860O5d.setImageWithPath(C04G0.LIZIZ);
                    }
                    this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c617860O5d, R.id.uat);
                    LinearLayout linearLayout = this.f12440m;
                    if (linearLayout != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
                    }
                    LinearLayout linearLayout2 = this.f12440m;
                    if (linearLayout2 != null) {
                        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
                        layoutParams.startToStart = 0;
                        layoutParams.endToEnd = 0;
                        layoutParams.bottomToBottom = 0;
                        layoutParams.topToTop = 0;
                        linearLayout2.addView(c617860O5d, layoutParams);
                    }
                }
            } else if (coverDiagnoseResult == CoverDiagnoseResult.AVERAGE_QUALITY) {
                C0O5U c0o5u = new C0O5U(this.a, this.u, getRecyclerviewImageUrls(), this.x);
                if (this.c) {
                    C617950O5m c617950O5m3 = this.u;
                    if (c617950O5m3 != null && (urlStructLIZJ3 = c617950O5m3.LIZJ()) != null && (urlList3 = urlStructLIZJ3.getUrlList()) != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList3)) != null) {
                        str5 = str3;
                    }
                    c0o5u.setImageWithUri(str5);
                } else {
                    c0o5u.setImageWithPath(C04G0.LIZIZ);
                }
                this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0o5u, R.id.uat);
                LinearLayout linearLayout3 = this.f12440m;
                if (linearLayout3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
                }
                LinearLayout linearLayout4 = this.f12440m;
                if (linearLayout4 != null) {
                    ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, -2);
                    layoutParams2.startToStart = 0;
                    layoutParams2.endToEnd = 0;
                    layoutParams2.bottomToBottom = 0;
                    layoutParams2.topToTop = 0;
                    linearLayout4.addView(c0o5u, layoutParams2);
                }
            } else if (coverDiagnoseResult == CoverDiagnoseResult.EXCELLENT_QUALITY) {
                C1108604Fd c1108604Fd = new C1108604Fd(this.a, this.x);
                if (this.c) {
                    C617950O5m c617950O5m4 = this.u;
                    if (c617950O5m4 == null || (urlStructLIZJ2 = c617950O5m4.LIZJ()) == null || (urlList2 = urlStructLIZJ2.getUrlList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) == null) {
                        str2 = "";
                    }
                    c1108604Fd.setImageWithUri(str2);
                } else {
                    c1108604Fd.setImageWithPath(C04G0.LIZIZ);
                }
                C617950O5m c617950O5m5 = this.u;
                if (c617950O5m5 == null || (strLJ = c617950O5m5.LJ()) == null) {
                    strLJ = "";
                }
                c1108604Fd.setTitle(strLJ);
                C617950O5m c617950O5m6 = this.u;
                if (c617950O5m6 != null && (c0o5vLIZLLL = c617950O5m6.LIZLLL()) != null && (strLIZ = c0o5vLIZLLL.LIZ()) != null) {
                    str5 = strLIZ;
                }
                c1108604Fd.setSubtitle(str5);
                LinearLayout linearLayout5 = this.f12440m;
                if (linearLayout5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout5);
                }
                LinearLayout linearLayout6 = this.f12440m;
                if (linearLayout6 != null) {
                    ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, -1);
                    layoutParams3.startToStart = 0;
                    layoutParams3.endToEnd = 0;
                    layoutParams3.bottomToBottom = 0;
                    layoutParams3.topToTop = 0;
                    linearLayout6.addView(c1108604Fd, layoutParams3);
                }
            }
        } else {
            C1108604Fd c1108604Fd2 = new C1108604Fd(this.a, this.x);
            if (this.c) {
                C617950O5m c617950O5m7 = this.u;
                if (c617950O5m7 != null && (urlStructLIZJ = c617950O5m7.LIZJ()) != null && (urlList = urlStructLIZJ.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                    str5 = str;
                }
                c1108604Fd2.setImageWithUri(str5);
            } else {
                c1108604Fd2.setImageWithPath(C04G0.LIZIZ);
            }
            c1108604Fd2.setTitleColor(R.color.__res_0x7f062450);
            String string = c1108604Fd2.getContext().getString(R.string.__res_0x7f111fb0);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c1108604Fd2.setTitle(string);
            String string2 = c1108604Fd2.getContext().getString(R.string.__res_0x7f111fb1);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c1108604Fd2.setSubtitle(string2);
            LinearLayout linearLayout7 = this.f12440m;
            if (linearLayout7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout7);
            }
            LinearLayout linearLayout8 = this.f12440m;
            if (linearLayout8 != null) {
                ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-1, -1);
                layoutParams4.startToStart = 0;
                layoutParams4.endToEnd = 0;
                layoutParams4.bottomToBottom = 0;
                layoutParams4.topToTop = 0;
                linearLayout8.addView(c1108604Fd2, layoutParams4);
            }
        }
        CreativeMonitorExperiment.LJII("cover_detect_popup_show", new ALambdaS932S0100000_48(this, 412));
    }

    public final void L1(String clickArea, String str) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        CreativeMonitorExperiment.LJII("cover_detect_popup_click", new ALambdaS57S2100000_48(this, str, clickArea, 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D1(java.lang.String r13, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.String>> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$getImageUri$1
            if (r0 == 0) goto L50
            r5 = r14
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$getImageUri$1 r5 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$getImageUri$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L50
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            java.lang.String r2 = "Image upload failed"
            r1 = 1
            if (r0 == 0) goto L30
            if (r0 != r1) goto L63
            kotlin.ResultKt.throwOnFailure(r4)
        L24:
            X.0LSu r4 = (X.C547570LSu) r4
            boolean r0 = r4.LIZ
            if (r0 == 0) goto L56
            java.lang.String r0 = r4.LIZIZ
            kotlin.Result.m1866constructorimpl(r0)
            return r0
        L30:
            kotlin.ResultKt.throwOnFailure(r4)
            androidx.lifecycle.LifecycleCoroutineScope r6 = r12.b
            if (r6 == 0) goto L6b
            kotlinx.coroutines.CoroutineDispatcher r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            r8 = 0
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$getImageUri$2$uploadImageDeffer$1 r9 = new com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$getImageUri$2$uploadImageDeffer$1
            r9.<init>(r13, r8)
            r10 = 2
            r11 = r8
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r6, r7, r8, r9, r10, r11)
            r5.label = r1
            java.lang.Object r4 = r0.await(r5)
            if (r4 != r3) goto L24
            return r3
        L50:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$getImageUri$1 r5 = new com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$getImageUri$1
            r5.<init>(r12, r14)
            goto L12
        L56:
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>(r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
            return r0
        L63:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L6b:
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>(r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView.D1(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018d  */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26, types: [T] */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r11v14, types: [T, com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.CoverQualityParams] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object T1(java.lang.String r19, kotlin.coroutines.Continuation<? super X.C617950O5m> r20) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView.T1(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015f A[PHI: r1
      0x015f: PHI (r1v11 int) = (r1v10 int), (r1v13 int), (r1v13 int), (r1v13 int) binds: [B:53:0x015c, B:38:0x0131, B:40:0x0137, B:42:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CoverDiagnosePanelContentView(android.content.Context r8, androidx.lifecycle.LifecycleCoroutineScope r9, boolean r10, java.lang.String r11, com.ss.android.ugc.aweme.feed.model.Aweme r12, long r13, java.lang.Long r15, java.lang.String r16, boolean r17, java.lang.String r18, kotlin.jvm.functions.Function0 r19, com.bytedance.dux.panel.header.BasicPanelDefaultHeader r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView.<init>(android.content.Context, androidx.lifecycle.LifecycleCoroutineScope, boolean, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, long, java.lang.Long, java.lang.String, boolean, java.lang.String, kotlin.jvm.functions.Function0, com.bytedance.dux.panel.header.BasicPanelDefaultHeader):void");
    }
}
