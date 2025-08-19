package com.ss.android.ugc.aweme.im.business.mediaselectpage.edit;

import X.AbstractC1866010yY8;
import X.C0M12;
import X.C0M19;
import X.C0M1J;
import X.C0M23;
import X.C0M7I;
import X.C0MXY;
import X.C0MXZ;
import X.C1407705We;
import X.C1435805cv;
import X.C1728520uyN;
import X.C1738890vF6;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C459910Hty;
import X.C560540Lrt;
import X.C567130M6a;
import X.InterfaceC560570Lrw;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.AObjectS151S0100000_13;
import Y.ASListenerS0S0201000_13;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumGestureExp;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaChooseResult;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.adapter.IMEditPreviewAdapter;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.adapter.IMMediaEditThumbAdapter;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.ImConversationParam;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS83S0110000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class IMEditPreviewFragment extends AbstractC1866010yY8 implements C0M1J, C0M23 {
    public static C0M12 C;
    public View A;
    public boolean h;
    public boolean k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f10537m;
    public View n;
    public View o;
    public TextView p;
    public TextView q;
    public TextView r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f10538t;
    public View u;
    public View v;
    public RecyclerView w;
    public RecyclerView x;
    public ImageView y;
    public DmtTextView z;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 468));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 465));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 466));
    public final boolean j = true;
    public float B = 1.0f;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "media_edit_preview";
    }

    @Override // X.C0M23
    public final void LLLIIII() {
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/mediaselectpage/edit/IMEditPreviewFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "IMEditPreviewFragment";
    }

    public final IMEditPreviewAdapter JV() {
        return (IMEditPreviewAdapter) this.f.getValue();
    }

    public final IMMediaEditThumbAdapter KV() {
        return (IMMediaEditThumbAdapter) this.g.getValue();
    }

    public final IMMediaEditViewModel MV() {
        return (IMMediaEditViewModel) this.e.getValue();
    }

    public final void WV() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS844S0100000_13(this, 467));
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.k) {
            WV();
            this.k = false;
        }
    }

    @Override // X.C0M23
    public final void LIZIZ() {
        View view = this.n;
        if (view != null) {
            view.setVisibility(4);
        }
        View view2 = this.l;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        VV(new ArrayList());
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        C567130M6a.LIZ.getClass();
        C567130M6a.LIZJ(this);
        C = null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        CharSequence text;
        super.onStart();
        boolean z = MV().h;
        View view = this.s;
        TextView textView = this.p;
        if (textView != null) {
            text = textView.getText();
        } else {
            text = null;
        }
        PV(view, String.valueOf(text), z);
    }

    public final void NV() {
        MediaModel value = MV().El1().getValue();
        if (value != null && isViewValid()) {
            this.h = true;
            boolean zWl1 = true ^ MV().wl1(value);
            MV().Bl1(value, zWl1, new ALambdaS83S0110000_13(this, zWl1, 6));
        }
    }

    public final void OV() {
        View view = this.l;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.n;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        VV(MV().ul1().getValue());
    }

    public final void UV() {
        TextView textView = this.p;
        if (textView != null) {
            textView.setSelected(MV().h);
        }
        float fVl1 = MV().vl1();
        if (fVl1 > 0.0f && MV().h) {
            TextView textView2 = this.r;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fVl1)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            TextView textView3 = this.r;
            if (textView3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('(');
                sb.append(str);
                sb.append("MB)");
                textView3.setText(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        TextView textView4 = this.r;
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(8);
    }

    @Override // X.C0M23
    public final View g3(boolean z) {
        C0M12 c0m12 = C;
        if (c0m12 != null) {
            return c0m12.g3(z);
        }
        return null;
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        C567130M6a.LIZ.getClass();
        C567130M6a.LIZIZ(this);
    }

    @Override // X.C0M1J
    public final void sg(Uri uri) {
        if (C459910Hty.LIZ()) {
            WV();
        } else {
            this.k = true;
        }
    }

    public final void VV(List<MediaModel> list) {
        int i;
        if (this.j) {
            i = 0;
        } else {
            i = 8;
        }
        if (list != null && !list.isEmpty()) {
            RecyclerView recyclerView = this.x;
            if (recyclerView != null) {
                recyclerView.setVisibility(i);
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = this.x;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.setVisibility(8);
    }

    @Override // X.C0M23
    public final void kQ(boolean z) {
        String str;
        IV(this, false, null, 14);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "2");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("isBackPress", str);
        C1866710yZG.LJFF("album_gesture", linkedHashMap);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onImEditOutDataEvent(ImEditOutData imEditOutData) {
        Intrinsics.checkNotNullParameter(imEditOutData, "imEditOutData");
        C1728520uyN.LIZ.getClass();
        C1728520uyN.LIZLLL(imEditOutData);
        SV(C1738890vF6.LIZIZ(imEditOutData));
        MediaModel value = MV().El1().getValue();
        if (value != null && isViewValid() && !MV().wl1(value)) {
            NV();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void SV(com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMMediaEditViewModel r0 = r5.MV()
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.El1()
            java.lang.Object r4 = r0.getValue()
            com.ss.android.ugc.aweme.im.service.model.MediaModel r4 = (com.ss.android.ugc.aweme.im.service.model.MediaModel) r4
            boolean r0 = X.C0M7I.LJIIIZ(r4, r6)
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.adapter.IMMediaEditThumbAdapter r2 = r5.KV()
            if (r4 == 0) goto L72
            java.util.List r0 = r2.getData()
            int r1 = r0.indexOf(r4)
            if (r1 < 0) goto L30
            java.util.List r0 = r2.getData()
            r0.set(r1, r4)
            java.lang.String r0 = ""
            r2.notifyItemChanged(r1, r0)
        L30:
            com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.adapter.IMEditPreviewAdapter r2 = r5.JV()
            if (r4 == 0) goto L6e
            java.util.List r0 = r2.getData()
            int r1 = r0.indexOf(r4)
            if (r1 < 0) goto L4c
            java.util.List r0 = r2.getData()
            r0.set(r1, r4)
            java.lang.String r0 = "edit"
            r2.notifyItemChanged(r1, r0)
        L4c:
            if (r6 == 0) goto L64
            com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.event.IMEditMediaEvent r3 = new com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.event.IMEditMediaEvent
            long r1 = r4.getId()
            com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMMediaEditViewModel r0 = r5.MV()
            com.ss.android.ugc.aweme.im.business.mediaselectpage.preview.model.MediaPreviewSettings r0 = r0.A
            java.lang.String r0 = r0.getConversationId()
            r3.<init>(r1, r6, r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r3)
        L64:
            com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMMediaEditViewModel r0 = r5.MV()
            boolean r0 = r0.h
            com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.ImMediaPreHandleManager.LIZIZ(r6, r0)
            return
        L6e:
            r2.getClass()
            goto L64
        L72:
            r2.getClass()
            goto L30
        L76:
            if (r4 == 0) goto L64
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMEditPreviewFragment.SV(com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam):void");
    }

    public final void TV(MediaModel mediaModel) {
        int iIndexOf;
        if (mediaModel != null && isViewValid() && !this.h && 1 != 0) {
            List<MediaModel> value = MV().ul1().getValue();
            if (value == null) {
                value = new ArrayList<>();
            }
            if (value.contains(mediaModel)) {
                iIndexOf = value.indexOf(mediaModel) + 1;
            } else {
                iIndexOf = -1;
            }
            C1407705We.LIZ(null, null, this.y, this.z, iIndexOf, false, false, false, true, 224);
            PV(this.o, "", MV().wl1(mediaModel));
            return;
        }
        C1407705We.LIZ(null, null, this.y, this.z, -1, false, false, false, true, 224);
    }

    @Override // X.C0M23
    public final void LLZLL(float f) {
        String str;
        if (f == this.B) {
            return;
        }
        this.B = f;
        int iMax = Math.max(0, (int) (255 * f));
        View view = getView();
        if (view != null) {
            view.setBackgroundColor(Color.argb(iMax, 0, 0, 0));
        }
        if (ImAlbumGestureExp.LIZLLL) {
            FragmentActivity activity = getActivity();
            if ((activity instanceof IMEditPreviewActivity) && activity != null) {
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_ALBUM;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateStatusBar -- alpha ");
                sb.append(f);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (f == 1.0f) {
                    ImmersionBar immersionBarWith = ImmersionBar.with(activity);
                    immersionBarWith.statusBarColor(R.color.TextReverse);
                    immersionBarWith.autoStatusBarDarkModeEnable(true);
                    immersionBarWith.init();
                } else {
                    if (C1865790yXm.LJIILJJIL()) {
                        str = "#FF161823";
                    } else {
                        str = "#00161823";
                    }
                    ImmersionBar immersionBarWith2 = ImmersionBar.with(activity);
                    immersionBarWith2.statusBarColor(str, f);
                    immersionBarWith2.autoStatusBarDarkModeEnable(true);
                    immersionBarWith2.init();
                }
            }
        }
        if (f == 1.0f) {
            OV();
            return;
        }
        View view2 = this.n;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        View view3 = this.l;
        if (view3 != null) {
            view3.setVisibility(4);
        }
        VV(new ArrayList());
    }

    @Override // X.C0M23
    public final void W1(float f, boolean z) {
        OV();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", ProfileManager.VERSION);
        C1866710yZG.LJFF("album_gesture", linkedHashMap);
    }

    public final void RV(MediaModel mediaModel, List list) {
        int size;
        if (!MV().f10535m) {
            View view = this.v;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size >= MV().ql1()) {
            View view2 = this.v;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            if (list != null && CollectionsKt___CollectionsKt.contains(list, mediaModel)) {
                View view3 = this.v;
                if (view3 != null) {
                    view3.setEnabled(true);
                }
                View view4 = this.v;
                if (view4 == null) {
                    return;
                }
                view4.setAlpha(1.0f);
                return;
            }
            View view5 = this.v;
            if (view5 != null) {
                view5.setEnabled(false);
            }
            View view6 = this.v;
            if (view6 == null) {
                return;
            }
            view6.setAlpha(0.3f);
            return;
        }
        View view7 = this.v;
        if (view7 != null) {
            view7.setVisibility(0);
        }
        View view8 = this.v;
        if (view8 != null) {
            view8.setEnabled(true);
        }
        View view9 = this.v;
        if (view9 == null) {
            return;
        }
        view9.setAlpha(1.0f);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String string;
        HashMap<Long, Object> mapLIZLLL;
        Object obj;
        HashMap<Long, Object> mapLIZLLL2;
        Resources resources;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        MV().cl1(this, C0M19.LIZ(AFLambdaS310S0000000_13.get$arr$(329), AFLambdaS367S0000000_13.get$arr$(161), new ALambdaS950S0100000_13(this, 60)), null, null);
        MV().ul1().observe(this, new AObjectS151S0100000_13(this, 88));
        ((LiveData) MV().F.getValue()).observe(this, new AObjectS151S0100000_13(this, 89));
        MV().El1().observe(this, new AObjectS151S0100000_13(this, 90));
        IMMediaEditViewModel iMMediaEditViewModelMV = MV();
        InterfaceC560570Lrw interfaceC560570Lrw = iMMediaEditViewModelMV.B;
        if (interfaceC560570Lrw instanceof C560540Lrt) {
            Intrinsics.checkNotNull(interfaceC560570Lrw);
            Pair<List<MediaModel>, Boolean> pairLIZ = interfaceC560570Lrw.LIZ();
            if (iMMediaEditViewModelMV.A.isChooseMode()) {
                NextLiveData<List<MediaModel>> nextLiveDataUl1 = iMMediaEditViewModelMV.ul1();
                InterfaceC560570Lrw interfaceC560570Lrw2 = iMMediaEditViewModelMV.B;
                Intrinsics.checkNotNull(interfaceC560570Lrw2);
                nextLiveDataUl1.setValue(interfaceC560570Lrw2.LIZJ());
            }
            InterfaceC560570Lrw interfaceC560570Lrw3 = iMMediaEditViewModelMV.B;
            Intrinsics.checkNotNull(interfaceC560570Lrw3);
            MediaModel mediaModelLIZIZ = interfaceC560570Lrw3.LIZIZ();
            if (mediaModelLIZIZ != null) {
                iMMediaEditViewModelMV.El1().setValue(mediaModelLIZIZ);
            }
            iMMediaEditViewModelMV.jl1(pairLIZ.getFirst(), pairLIZ.getSecond().booleanValue());
        }
        this.A = view;
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k___res_0x7f0a4cb5);
        this.f10537m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_h_res_0x7f0ac445);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.koh);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.og3);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cn1);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cny);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._29x_res_0x7f0abdb5);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cnz);
        this.f10538t = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bko);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        this.w = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vp6);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._18d_res_0x7f0ab728);
        this.x = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wq1);
        this.y = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nhy);
        this.z = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5gy_res_0x7f0acef1);
        View view2 = this.f10537m;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 2509));
        }
        View view3 = this.n;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 2510));
        }
        View view4 = this.o;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 2511));
        }
        TextView textView = this.p;
        if (textView != null) {
            textView.setSelected(MV().h);
        }
        View view5 = this.s;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS40S0100000_2(this, 2512));
        }
        TextView textView2 = this.f10538t;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 2507));
        }
        TextView textView3 = this.q;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        JV().d = this;
        View view6 = this.v;
        int i2 = 8;
        if (view6 != null) {
            if (!MV().f10535m) {
                i = 8;
            } else {
                i = 0;
            }
            view6.setVisibility(i);
        }
        View view7 = this.u;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new ACListenerS40S0100000_2(this, 2508));
        }
        View view8 = this.u;
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            string = resources.getString(R.string.__res_0x7f113a8f);
        } else {
            string = null;
        }
        C1435805cv.LIZJ(view8, string);
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            recyclerView.setAdapter(JV());
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            recyclerView.setItemViewCacheSize(3);
            recyclerView.setItemAnimator(null);
            new PagerSnapHelper().attachToRecyclerView(recyclerView);
            recyclerView.addOnScrollListener(new ASListenerS0S0201000_13(recyclerView, this, 0));
        }
        TV(MV().El1().getValue());
        C0MXZ c0mxz = new C0MXZ();
        c0mxz.a = new C0MXY() { // from class: X.0M10
            @Override // X.C0MXY
            public final void onActionDown() {
                View view9 = this.LIZ.s;
                if (view9 != null) {
                    view9.requestFocus();
                }
            }
        };
        c0mxz.LJIIJ(this.v, this.s, null, null, null, this.o);
        View view9 = this.v;
        if (view9 != null) {
            MediaModel value = MV().El1().getValue();
            if (value == null || !value.isGif()) {
                i2 = 0;
            }
            view9.setVisibility(i2);
        }
        View view10 = this.v;
        if (view10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view10, new ACListenerS50S0100000_13(this, 169));
        }
        RecyclerView recyclerView2 = this.x;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(KV());
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            List<MediaModel> value2 = MV().ul1().getValue();
            if (value2 != null) {
                ArrayList arrayList = new ArrayList();
                for (MediaModel mediaModel : value2) {
                    MediaModel mediaModelClone = mediaModel.clone();
                    InterfaceC560570Lrw interfaceC560570Lrw4 = MV().B;
                    if (interfaceC560570Lrw4 != null && (mapLIZLLL = interfaceC560570Lrw4.LIZLLL()) != null && true == mapLIZLLL.containsKey(Long.valueOf(mediaModel.getId()))) {
                        InterfaceC560570Lrw interfaceC560570Lrw5 = MV().B;
                        if (interfaceC560570Lrw5 != null && (mapLIZLLL2 = interfaceC560570Lrw5.LIZLLL()) != null) {
                            obj = mapLIZLLL2.get(Long.valueOf(mediaModel.getId()));
                        } else {
                            obj = null;
                        }
                        C0M7I.LJIIIZ(mediaModelClone, obj);
                    }
                    arrayList.add(mediaModelClone);
                }
                IMMediaEditThumbAdapter iMMediaEditThumbAdapterKV = KV();
                iMMediaEditThumbAdapterKV.getData().clear();
                iMMediaEditThumbAdapterKV.getData().addAll(arrayList);
                iMMediaEditThumbAdapterKV.notifyDataSetChanged();
                recyclerView2.setVisibility(0);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (10 == i && 7 == i2) {
            SV(C1738890vF6.LIZJ(intent));
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        LayoutInflater layoutInflaterLIZJ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null && (layoutInflaterLIZJ = IMMediaAlbumLargeFontExpKt.LIZJ(activity)) != null) {
            inflater = layoutInflaterLIZJ;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d180c, viewGroup, false);
    }

    public final void PV(View view, String str, boolean z) {
        String string;
        if (z) {
            string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113d96);
        } else {
            string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113d97);
        }
        Intrinsics.checkNotNull(string);
        if (str.length() == 0) {
            C1435805cv.LIZIZ(view, string);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
        C1435805cv.LIZIZ(view, spannableStringBuilder.toString());
    }

    public static void IV(IMEditPreviewFragment iMEditPreviewFragment, boolean z, String enterFrom, int i) {
        IMEditPreviewActivity iMEditPreviewActivity;
        int i2;
        if ((i & 8) != 0) {
            enterFrom = "";
        }
        FragmentActivity activity = iMEditPreviewFragment.getActivity();
        if ((activity instanceof IMEditPreviewActivity) && (iMEditPreviewActivity = (IMEditPreviewActivity) activity) != null) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intent intent = new Intent();
            if (z) {
                i2 = 7;
            } else {
                i2 = 2011;
            }
            ArrayList arrayList = new ArrayList();
            List<MediaModel> value = iMEditPreviewActivity.Y3().ul1().getValue();
            if (value != null) {
                arrayList.addAll(value);
            }
            if (z) {
                if (arrayList.isEmpty()) {
                    MediaModel value2 = iMEditPreviewActivity.Y3().El1().getValue();
                    if (value2 != null) {
                        if (iMEditPreviewActivity.Y3().ml1(value2) == -2) {
                            iMEditPreviewActivity.Y3().getClass();
                            MediaChooseViewModel2.Cl1(iMEditPreviewActivity);
                            return;
                        } else {
                            if (value2.isVideo() && !iMEditPreviewActivity.Y3().f.getSupportVideo()) {
                                C1745020vOz.LIZIZ(iMEditPreviewActivity, R.string.__res_0x7f114568, 0, 12);
                                return;
                            }
                            iMEditPreviewActivity.Y3().getClass();
                            if (MediaChooseViewModel2.ll1(value2, iMEditPreviewActivity)) {
                                return;
                            } else {
                                arrayList.add(value2);
                            }
                        }
                    }
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        MediaModel mediaModel = (MediaModel) it.next();
                        if (iMEditPreviewActivity.Y3().ml1(mediaModel) == -2) {
                            arrayList2.add(mediaModel);
                        }
                        if (mediaModel.isVideo() && !iMEditPreviewActivity.Y3().f.getSupportVideo()) {
                            arrayList2.add(mediaModel);
                        }
                    }
                    if (C1748690vUu.LIZIZ(arrayList2)) {
                        arrayList.removeAll(arrayList2);
                        C1745020vOz.LIZIZ(iMEditPreviewActivity, R.string.__res_0x7f114568, 0, 12);
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                }
            }
            boolean z2 = iMEditPreviewActivity.Y3().h;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(iMEditPreviewActivity.Y3().f10536t);
            MediaChooseResult mediaChooseResult = new MediaChooseResult(z2, false, arrayList, false, arrayList3);
            ImConversationParam imConversationParam = new ImConversationParam();
            imConversationParam.setConversationId(iMEditPreviewActivity.Y3().A.getFromConversationId());
            mediaChooseResult.setImConversationParam(imConversationParam);
            intent.putExtra("extra_choose_result", mediaChooseResult);
            intent.putExtra("extra_choose_enter_from", enterFrom);
            iMEditPreviewActivity.setResult(i2, intent);
            iMEditPreviewActivity.finish();
            iMEditPreviewActivity.overridePendingTransition(0, 0);
        }
    }
}
