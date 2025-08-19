package com.ss.android.ugc.gamora.editor.sticker.panel.ui;

import X.AbstractC1379640ltf;
import X.C0X0R;
import X.C0XNL;
import X.C1373670lk2;
import X.C1378960lsZ;
import X.C1379580ltZ;
import X.C1379590lta;
import X.C1379600ltb;
import X.C1379610ltc;
import X.C1379620ltd;
import X.C1380820lvZ;
import X.C23659098s;
import X.C567970M9g;
import X.C731830SgU;
import X.C744740T3d;
import X.C759160TjT;
import X.InterfaceC1379250lt2;
import X.InterfaceC1379400ltH;
import X.InterfaceC1379410ltI;
import X.InterfaceC1379550ltW;
import X.InterfaceC1379660lth;
import X.InterfaceC1379800ltv;
import X.InterfaceC1380590lvC;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS19S0100000_29;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.EditorStickerPanelEnableDeleteCustomSticker;
import com.ss.android.ugc.aweme.property.EditorStickerPannelAccessIMSticker;
import com.ss.android.ugc.aweme.property.EnableEditorRecentlyUsedStickersFilter;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerImageModel;
import com.ss.android.ugc.aweme.sticker.CustomStickerList;
import com.ss.android.ugc.aweme.sticker.CustomStickerWrapper;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt$mobEmojiDataInFav$$inlined$mobOpti$1;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS119S0201000_29;
import kotlin.jvm.internal.ALambdaS23S0401000_29;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS66S0301000_29;
import kotlin.jvm.internal.ALambdaS79S0201000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS88S0210000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public final class MyStickerRecyclerViewContainer extends FrameLayout {
    public final InterfaceC1379250lt2 a;
    public final InterfaceC1379660lth b;
    public final InterfaceC1379550ltW c;
    public final InterfaceC1379800ltv d;
    public final MutableLiveData<Integer> e;
    public final int f;
    public RecyclerView g;
    public FrameLayout h;
    public DoubleColorBallAnimationView i;
    public ViewGroup j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f13870m;
    public MyStickerRecyclerViewAdapter n;
    public long o;
    public final Lazy p;
    public final Drawable q;

    public MyStickerRecyclerViewContainer() {
        throw null;
    }

    public final long getLastScrollMobTimeStamp() {
        return this.o;
    }

    public final MutableLiveData<Integer> getPageSelectStatus() {
        return this.e;
    }

    public final InterfaceC1379800ltv getStickerClickListener() {
        return this.d;
    }

    public final TextView getButton() {
        TextView textView = this.f13870m;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("button");
        return null;
    }

    public final TextView getDesc() {
        TextView textView = this.l;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("desc");
        return null;
    }

    public final ViewGroup getErrorView() {
        ViewGroup viewGroup = this.j;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorView");
        return null;
    }

    public final DoubleColorBallAnimationView getLoadingView() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.i;
        if (doubleColorBallAnimationView != null) {
            return doubleColorBallAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        return null;
    }

    public final FrameLayout getLoadingViewContainer() {
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingViewContainer");
        return null;
    }

    public final Observer<Integer> getPageObserver() {
        return (Observer) this.p.getValue();
    }

    public final RecyclerView getRv() {
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rv");
        return null;
    }

    public final TextView getTitle() {
        TextView textView = this.k;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e.observeForever(getPageObserver());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.removeObserver(getPageObserver());
    }

    public final class MyStickerRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public ArrayList<CustomStickerWrapper> a;
        public ArrayList<InfoStickerItem> b;
        public ArrayList<CustomStickerWrapper> c;
        public boolean d;
        public C744740T3d e;
        public final /* synthetic */ MyStickerRecyclerViewContainer f;

        public final int LLLLIL() {
            int size;
            ArrayList<CustomStickerWrapper> arrayList = this.a;
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList<CustomStickerWrapper> arrayList2 = this.a;
                Intrinsics.checkNotNull(arrayList2);
                size = arrayList2.size() + 1;
            } else {
                size = 0;
            }
            if (this.a.size() > 8 && EditorStickerPannelAccessIMSticker.LIZ() && !this.d) {
                return 9;
            }
            return size;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            int size;
            ArrayList<CustomStickerWrapper> arrayList = this.c;
            int size2 = 0;
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList<CustomStickerWrapper> arrayList2 = this.c;
                Intrinsics.checkNotNull(arrayList2);
                size = arrayList2.size() + 1;
            } else {
                size = 0;
            }
            ArrayList<InfoStickerItem> arrayList3 = this.b;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ArrayList<InfoStickerItem> arrayList4 = this.b;
                Intrinsics.checkNotNull(arrayList4);
                size2 = arrayList4.size() + 1;
            }
            return size2 + LLLLIL() + size;
        }

        public final String LLLLL(int i) {
            if (!(!this.b.isEmpty()) || i > this.b.size()) {
                return "custom";
            }
            return LiveAudienceAvatarConfig.DEFAULT;
        }

        public final void LLLLLILLIL(ArrayList<InfoStickerItem> newStickers) {
            Intrinsics.checkNotNullParameter(newStickers, "newStickers");
            this.b.size();
            this.b.clear();
            this.b.addAll(newStickers);
            notifyDataSetChanged();
        }

        public final boolean LLLLLIL(int i) {
            int size;
            int size2;
            ArrayList<InfoStickerItem> arrayList = this.b;
            if (arrayList != null && !arrayList.isEmpty()) {
                size = this.b.size() + 1;
            } else {
                size = 0;
            }
            ArrayList<CustomStickerWrapper> arrayList2 = this.a;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                size2 = this.a.size() + 1;
            } else {
                size2 = 0;
            }
            if (i < size) {
                InfoStickerItem infoStickerItem = (InfoStickerItem) CollectionsKt___CollectionsKt.getOrNull(this.b, i - 1);
                if (infoStickerItem == null) {
                    return false;
                }
                return infoStickerItem.isIMSticker();
            }
            if (i < size + size2) {
                return false;
            }
            return true;
        }

        public final String LLLLJI(int i) {
            int size;
            CustomStickerWrapper customStickerWrapper;
            CustomSticker sticker;
            String id;
            int size2;
            CustomStickerWrapper customStickerWrapper2;
            CustomSticker sticker2;
            CustomSticker sticker3;
            Boolean boolValueOf;
            InfoStickerEffect infoStickerEffect;
            String id2 = "";
            if (EditorStickerPannelAccessIMSticker.LIZ()) {
                ArrayList<InfoStickerItem> arrayList = this.b;
                int size3 = 0;
                if (arrayList != null && !arrayList.isEmpty()) {
                    size2 = this.b.size() + 1;
                } else {
                    size2 = 0;
                }
                ArrayList<CustomStickerWrapper> arrayList2 = this.a;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    size3 = this.a.size() + 1;
                }
                if (i < size2) {
                    InfoStickerItem infoStickerItem = (InfoStickerItem) CollectionsKt___CollectionsKt.getOrNull(this.b, i - 1);
                    if (infoStickerItem != null) {
                        boolValueOf = Boolean.valueOf(infoStickerItem.isIMSticker());
                    } else {
                        boolValueOf = null;
                    }
                    if (C759160TjT.LIZLLL(boolValueOf)) {
                        if (infoStickerItem == null) {
                            return null;
                        }
                    } else if (infoStickerItem == null || ((infoStickerEffect = infoStickerItem.getInfoStickerEffect()) != null && (id2 = infoStickerEffect.getId()) != null)) {
                        return id2;
                    }
                    return infoStickerItem.getEffectId();
                }
                if (i < size2 + size3) {
                    CustomStickerWrapper customStickerWrapper3 = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(this.a, (i - size2) - 1);
                    if (customStickerWrapper3 == null || (sticker3 = customStickerWrapper3.getSticker()) == null) {
                        return null;
                    }
                    return sticker3.getId();
                }
                int i2 = ((i - size2) - size3) - 1;
                ArrayList<CustomStickerWrapper> arrayList3 = this.c;
                if (arrayList3 == null || (customStickerWrapper2 = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(arrayList3, i2)) == null || (sticker2 = customStickerWrapper2.getSticker()) == null) {
                    return null;
                }
                return sticker2.getId();
            }
            if ((!this.b.isEmpty()) && i >= 1 && i <= this.b.size()) {
                InfoStickerItem infoStickerItem2 = (InfoStickerItem) CollectionsKt___CollectionsKt.getOrNull(this.b, i - 1);
                if (infoStickerItem2 == null) {
                    return "";
                }
                InfoStickerEffect infoStickerEffect2 = infoStickerItem2.getInfoStickerEffect();
                if (infoStickerEffect2 == null || (id = infoStickerEffect2.getId()) == null) {
                    return infoStickerItem2.getEffectId();
                }
                return id;
            }
            if (this.b.isEmpty()) {
                size = i - 1;
            } else {
                size = (i - this.b.size()) - 2;
            }
            if (size < 0 || size >= this.a.size() || (customStickerWrapper = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(this.a, size)) == null || (sticker = customStickerWrapper.getSticker()) == null) {
                return null;
            }
            return sticker.getId();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            int size;
            ArrayList<InfoStickerItem> arrayList = this.b;
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList<InfoStickerItem> arrayList2 = this.b;
                Intrinsics.checkNotNull(arrayList2);
                size = arrayList2.size() + 1;
            } else {
                size = 0;
            }
            int iLLLLIL = LLLLIL();
            if (this.b.isEmpty()) {
                if (i == 0) {
                    return 2;
                }
                if (i > 0 && i < iLLLLIL) {
                    CustomStickerWrapper customStickerWrapper = this.a.get(i - 1);
                    Intrinsics.checkNotNullExpressionValue(customStickerWrapper, "get(...)");
                    CustomSticker sticker = customStickerWrapper.getSticker();
                    if (sticker != null && sticker.isEntrance()) {
                        return 4;
                    }
                    return 3;
                }
                if (i == iLLLLIL) {
                    return 5;
                }
                return 6;
            }
            if (i == 0) {
                return 0;
            }
            if (i > 0 && i < size) {
                return 1;
            }
            if (i == size) {
                return 2;
            }
            if (i > size && i < size + iLLLLIL) {
                CustomStickerWrapper customStickerWrapper2 = this.a.get((i - this.b.size()) - 2);
                Intrinsics.checkNotNullExpressionValue(customStickerWrapper2, "get(...)");
                CustomSticker sticker2 = customStickerWrapper2.getSticker();
                if (sticker2 != null && sticker2.isEntrance()) {
                    return 4;
                }
                return 3;
            }
            if (i == size + iLLLLIL) {
                return 5;
            }
            return 6;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            switch (i) {
                case 0:
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dda, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    final String str = "最近用过";
                    return new AbstractC1379640ltf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, str) { // from class: X.0lte
                        public final View a;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                            Intrinsics.checkNotNullParameter(str, "header");
                            this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ltl)).setText(str);
                        }
                    };
                case 1:
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ddb, parent, false);
                    MyStickerRecyclerViewContainer myStickerRecyclerViewContainer = this.f;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    return new C1379600ltb(myStickerRecyclerViewContainer, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                case 2:
                    if (EditorStickerPannelAccessIMSticker.LIZ()) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dd7, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                        return new C1379590lta(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    }
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dda, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                    final String str2 = "导入的贴纸";
                    return new AbstractC1379640ltf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, str2) { // from class: X.0lte
                        public final View a;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "view");
                            Intrinsics.checkNotNullParameter(str2, "header");
                            this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4;
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.ltl)).setText(str2);
                        }
                    };
                case 3:
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ddb, parent, false);
                    MyStickerRecyclerViewContainer myStickerRecyclerViewContainer2 = this.f;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                    return new C1379610ltc(myStickerRecyclerViewContainer2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                case 4:
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dd6, parent, false);
                    MyStickerRecyclerViewContainer myStickerRecyclerViewContainer3 = this.f;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
                    return new C1379580ltZ(myStickerRecyclerViewContainer3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
                case 5:
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dda, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
                    final String str3 = "添加的表情";
                    return new AbstractC1379640ltf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, str3) { // from class: X.0lte
                        public final View a;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, "view");
                            Intrinsics.checkNotNullParameter(str3, "header");
                            this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7;
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, R.id.ltl)).setText(str3);
                        }
                    };
                case 6:
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ddb, parent, false);
                    MyStickerRecyclerViewContainer myStickerRecyclerViewContainer4 = this.f;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
                    return new C1379620ltd(myStickerRecyclerViewContainer4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
                default:
                    throw new IllegalStateException("Not Support Type");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
            int size;
            CustomStickerWrapper customStickerWrapper;
            CustomSticker sticker;
            String url;
            InfoStickerEffect infoStickerEffect;
            String strRelease;
            ProviderEffect sticker2;
            int size2;
            int size3;
            String url2;
            Intrinsics.checkNotNullParameter(holder, "holder");
            String url3 = null;
            boolean z = true;
            if (holder instanceof C1379610ltc) {
                if (this.b.isEmpty()) {
                    size3 = i - 1;
                } else {
                    size3 = (i - this.b.size()) - 2;
                }
                C1379610ltc c1379610ltc = (C1379610ltc) holder;
                final CustomSticker sticker3 = this.a.get(size3).getSticker();
                final ALambdaS79S0201000_29 aLambdaS79S0201000_29 = new ALambdaS79S0201000_29(this, size3, holder, 8);
                c1379610ltc.getClass();
                if (sticker3 != null) {
                    CustomStickerImageModel thumbnail = sticker3.getThumbnail();
                    if (thumbnail != null && (url2 = thumbnail.getUrl()) != null && url2.length() > 0) {
                        CustomStickerImageModel thumbnail2 = sticker3.getThumbnail();
                        if (thumbnail2 != null) {
                            url3 = thumbnail2.getUrl();
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) url3);
                        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                        lightenImageRequestBuilderLoad.LJIIZILJ = c1379610ltc.d.q;
                        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                        lightenImageRequestBuilderLoad.into(c1379610ltc.b);
                        lightenImageRequestBuilderLoad.display();
                    }
                    if (((Boolean) EditorStickerPanelEnableDeleteCustomSticker.LIZ.getValue()).booleanValue()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c1379610ltc.a, new View.OnLongClickListener() { // from class: X.051q
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    return LIZ(this, view);
                                }
                                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13283051q.class.getName());
                                return LIZ(this, view);
                            }

                            public static boolean LIZ(ViewOnLongClickListenerC13283051q viewOnLongClickListenerC13283051q, View view) {
                                String simpleName;
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",3,");
                                        sb.append(viewOnLongClickListenerC13283051q.toString());
                                        sb.append(',');
                                        if (view == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.pa.ui.MyStickerRecyclerViewContainer$CustomStickerViewHolder$bindCustomSticker$1", "com_ss_android_ugc_gamora_editor_sticker_panel_ui_MyStickerRecyclerViewContainer$CustomStickerViewHolder$bindCustomSticker$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                aLambdaS79S0201000_29.invoke(sticker3);
                                if (Boolean.TRUE != null) {
                                    return true;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        });
                    }
                    C1373670lk2.LJ(c1379610ltc.a, 300, new ALambdaS66S0301000_29(c1379610ltc.d, c1379610ltc, sticker3, size3, 7));
                    return;
                }
                return;
            }
            if (holder instanceof C1379580ltZ) {
                if (this.b.isEmpty()) {
                    size2 = i - 1;
                } else {
                    size2 = (i - this.b.size()) - 2;
                }
                C1379580ltZ c1379580ltZ = (C1379580ltZ) holder;
                CustomSticker sticker4 = this.a.get(size2).getSticker();
                c1379580ltZ.b.setBackgroundResource(R.drawable.__res_0x7f0832f1);
                c1379580ltZ.h2();
                C1373670lk2.LJ(c1379580ltZ.a, 300, new ALambdaS303S0300000_29(c1379580ltZ.f, c1379580ltZ, sticker4, 41));
                return;
            }
            if (holder instanceof C1379600ltb) {
                C1379600ltb c1379600ltb = (C1379600ltb) holder;
                InfoStickerItem infoStickerItem = this.b.get(i - 1);
                c1379600ltb.getClass();
                if (infoStickerItem == null) {
                    return;
                }
                if (infoStickerItem.getIconUrl().length() > 0 && infoStickerItem.getEffectId().length() > 0) {
                    if (infoStickerItem.isIMSticker()) {
                        View view = c1379600ltb.a;
                        InfoStickerEffect infoStickerEffect2 = infoStickerItem.getInfoStickerEffect();
                        if (infoStickerEffect2 == null || (sticker2 = infoStickerEffect2.getSticker()) == null || (strRelease = sticker2.getTitle()) == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("");
                            sb.append(c1379600ltb.a.getResources().getString(R.string.__res_0x7f1185e8));
                            strRelease = StringBuilderCache.release(sb);
                        }
                        view.setContentDescription(strRelease);
                    } else {
                        View view2 = c1379600ltb.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(infoStickerItem.getName());
                        sb2.append(c1379600ltb.a.getResources().getString(R.string.__res_0x7f1185e8));
                        view2.setContentDescription(StringBuilderCache.release(sb2));
                    }
                    if (infoStickerItem.isEmoji()) {
                        SmartImageView smartImageView = c1379600ltb.b;
                        int i2 = c1379600ltb.d;
                        smartImageView.setPadding(i2, i2, i2, i2);
                    } else {
                        c1379600ltb.b.setPadding(0, 0, 0, 0);
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(infoStickerItem.getIconUrl());
                    lightenImageRequestBuilderLoad2.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad2.LJIIZILJ = c1379600ltb.e.q;
                    lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.FIT_CENTER);
                    lightenImageRequestBuilderLoad2.into(c1379600ltb.b);
                    lightenImageRequestBuilderLoad2.display();
                    C1373670lk2.LJ(c1379600ltb.a, 300, new ALambdaS66S0301000_29(c1379600ltb.e, i, infoStickerItem, c1379600ltb, 9));
                    return;
                }
                if (infoStickerItem.getInfoStickerEffect() == null || (infoStickerEffect = infoStickerItem.getInfoStickerEffect()) == null) {
                    return;
                }
                View view3 = c1379600ltb.a;
                view3.setContentDescription(view3.getResources().getString(R.string.__res_0x7f1185e8));
                if (infoStickerItem.isEmoji()) {
                    SmartImageView smartImageView2 = c1379600ltb.b;
                    int i3 = c1379600ltb.d;
                    smartImageView2.setPadding(i3, i3, i3, i3);
                } else {
                    c1379600ltb.b.setPadding(0, 0, 0, 0);
                }
                Object objLIZ = C23659098s.LIZ(Boolean.valueOf(!TextUtils.isEmpty(infoStickerItem.getIconUrl())), infoStickerItem.getIconUrl());
                ProviderEffect.StickerBean thumbnailSticker = infoStickerEffect.getThumbnailSticker();
                if (thumbnailSticker != null) {
                    url3 = thumbnailSticker.getUrl();
                }
                if (objLIZ == null) {
                    objLIZ = url3;
                }
                String str = (String) objLIZ;
                if (str != null) {
                    MyStickerRecyclerViewContainer myStickerRecyclerViewContainer = c1379600ltb.e;
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(str);
                    lightenImageRequestBuilderLoad3.into(c1379600ltb.b);
                    lightenImageRequestBuilderLoad3.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad3.LJIIZILJ = myStickerRecyclerViewContainer.q;
                    lightenImageRequestBuilderLoad3.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.FIT_CENTER);
                    lightenImageRequestBuilderLoad3.display();
                }
                C1373670lk2.LJ(c1379600ltb.a, 300, new ALambdaS23S0401000_29(c1379600ltb.e, i, infoStickerEffect, infoStickerItem, c1379600ltb, 3));
                return;
            }
            if (holder instanceof C1379620ltd) {
                ArrayList<InfoStickerItem> arrayList = this.b;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList<InfoStickerItem> arrayList2 = this.b;
                    Intrinsics.checkNotNull(arrayList2);
                    size = arrayList2.size() + 1;
                } else {
                    size = 0;
                }
                int iLLLLIL = ((i - size) - LLLLIL()) - 1;
                C1379620ltd c1379620ltd = (C1379620ltd) holder;
                ArrayList<CustomStickerWrapper> arrayList3 = this.c;
                if (arrayList3 != null && (customStickerWrapper = arrayList3.get(iLLLLIL)) != null && (sticker = customStickerWrapper.getSticker()) != null) {
                    View view4 = c1379620ltd.a;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(sticker.getTitle());
                    sb3.append(c1379620ltd.a.getResources().getString(R.string.__res_0x7f1185e8));
                    view4.setContentDescription(StringBuilderCache.release(sb3));
                    CustomStickerImageModel sticker5 = sticker.getSticker();
                    if (sticker5 != null && (url = sticker5.getUrl()) != null && url.length() > 0) {
                        CustomStickerImageModel sticker6 = sticker.getSticker();
                        if (sticker6 != null) {
                            url3 = sticker6.getUrl();
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load((Object) url3);
                        lightenImageRequestBuilderLoad4.autoPlayAnimations(true);
                        lightenImageRequestBuilderLoad4.LJIIZILJ = c1379620ltd.d.q;
                        lightenImageRequestBuilderLoad4.bitmapConfig(Bitmap.Config.ARGB_8888);
                        lightenImageRequestBuilderLoad4.actualImageScaleType(ScaleType.FIT_CENTER);
                        lightenImageRequestBuilderLoad4.into(c1379620ltd.b);
                        lightenImageRequestBuilderLoad4.display();
                    }
                    C1373670lk2.LJ(c1379620ltd.a, 300, new ALambdaS66S0301000_29(c1379620ltd.d, c1379620ltd, sticker, iLLLLIL, 8));
                    return;
                }
                c1379620ltd.getClass();
                return;
            }
            if (!(holder instanceof C1379590lta)) {
                return;
            }
            C1379590lta c1379590lta = (C1379590lta) holder;
            if (this.a.size() <= 8 || !EditorStickerPannelAccessIMSticker.LIZ()) {
                z = false;
            }
            boolean z2 = this.d;
            ALambdaS119S0201000_29 aLambdaS119S0201000_29 = new ALambdaS119S0201000_29(this, this.f, i, 8);
            c1379590lta.getClass();
            if (z) {
                c1379590lta.h2().setVisibility(0);
                if (C759160TjT.LIZLLL(Boolean.valueOf(z2))) {
                    C731830SgU.LIZJ.LIZ("收起");
                    c1379590lta.h2().setContentDescription(c1379590lta.a.getContext().getString(R.string.__res_0x7f11314c));
                } else {
                    C731830SgU.LIZJ.LIZ("展开");
                    c1379590lta.h2().setContentDescription(c1379590lta.a.getContext().getString(R.string.__res_0x7f112c77));
                }
                C1373670lk2.LIZLLL(c1379590lta.h2(), new ALambdaS88S0210000_29(z2, (boolean) c1379590lta, (C1379590lta) aLambdaS119S0201000_29, (Function0<Unit>) 4));
                return;
            }
            c1379590lta.h2().setVisibility(8);
        }

        public MyStickerRecyclerViewAdapter(MyStickerRecyclerViewContainer myStickerRecyclerViewContainer, ArrayList<CustomStickerWrapper> customStickerList, ArrayList<InfoStickerItem> lruStickers) {
            Intrinsics.checkNotNullParameter(customStickerList, "customStickerList");
            Intrinsics.checkNotNullParameter(lruStickers, "lruStickers");
            this.f = myStickerRecyclerViewContainer;
            this.a = customStickerList;
            this.b = lruStickers;
        }
    }

    public final void LIZIZ() {
        getLoadingView().LIZIZ();
        getLoadingViewContainer().setVisibility(0);
        getErrorView().setVisibility(4);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final C1378960lsZ c1378960lsZ = new C1378960lsZ();
        c1378960lsZ.LIZIZ = "我的";
        String creationId = this.c.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        c1378960lsZ.LJI = creationId;
        c1378960lsZ.LIZ = "tab";
        this.a.LJIJJLI(new InterfaceC1379410ltI() { // from class: X.0ltO
            @Override // X.InterfaceC1379410ltI
            public final void onFail() {
                this.LIZ.getLoadingView().e = false;
                this.LIZ.getLoadingViewContainer().setVisibility(4);
                this.LIZ.getErrorView().setVisibility(0);
                C1378960lsZ c1378960lsZ2 = c1378960lsZ;
                long j = jCurrentTimeMillis;
                c1378960lsZ2.LIZLLL = false;
                c1378960lsZ2.LIZJ = System.currentTimeMillis() - j;
                C1379300lt7.LIZJ(c1378960lsZ2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v10 */
            /* JADX WARN: Type inference failed for: r2v3, types: [T, java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v9 */
            @Override // X.InterfaceC1379410ltI
            public final void LIZ(CustomStickerList customStickerList) {
                ArrayList<CustomStickerWrapper> arrayList;
                this.LIZ.getLoadingView().e = false;
                this.LIZ.getLoadingViewContainer().setVisibility(4);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = C1374550llS.LIZ();
                if (!this.LIZ.c.LJIIIZ() && customStickerList != null) {
                    ArrayList<CustomStickerWrapper> stickerList = customStickerList.getStickerList();
                    if (stickerList != null) {
                        stickerList.clear();
                    }
                    customStickerList.setHasMore(false);
                }
                if (EditorStickerPannelAccessIMSticker.LIZ()) {
                    MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = this.LIZ.n;
                    if (myStickerRecyclerViewAdapter != null) {
                        ArrayList<InfoStickerItem> lruStickers = (ArrayList) objectRef.element;
                        Intrinsics.checkNotNullParameter(lruStickers, "lruStickers");
                        if (customStickerList == null || (arrayList = customStickerList.getStickerList()) == null) {
                            arrayList = new ArrayList<>();
                        }
                        myStickerRecyclerViewAdapter.a = arrayList;
                        myStickerRecyclerViewAdapter.b = lruStickers;
                        myStickerRecyclerViewAdapter.notifyDataSetChanged();
                    }
                    if (EnableEditorRecentlyUsedStickersFilter.LIZ()) {
                        C731830SgU c731830SgU = C731830SgU.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("IM sticker use ");
                        sb.append(((ArrayList) objectRef.element).size());
                        c731830SgU.LIZ(StringBuilderCache.release(sb));
                        final MyStickerRecyclerViewContainer myStickerRecyclerViewContainer = this.LIZ;
                        myStickerRecyclerViewContainer.a.LJIL(new InterfaceC1379400ltH() { // from class: X.0ltL
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.InterfaceC1379400ltH
                            public final void onSuccess(List<CustomStickerWrapper> list) {
                                Integer numValueOf;
                                String id;
                                C731830SgU c731830SgU2 = C731830SgU.LIZJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("IM sticker size ");
                                if (list != null) {
                                    numValueOf = Integer.valueOf(list.size());
                                } else {
                                    numValueOf = null;
                                }
                                sb2.append(numValueOf);
                                c731830SgU2.LIZ(StringBuilderCache.release(sb2));
                                Ref.ObjectRef<ArrayList<InfoStickerItem>> objectRef2 = objectRef;
                                ArrayList<InfoStickerItem> arrayList2 = objectRef2.element;
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj : arrayList2) {
                                    InfoStickerItem infoStickerItem = (InfoStickerItem) obj;
                                    boolean z = true;
                                    if (infoStickerItem.isIMSticker()) {
                                        if (list != null && !list.isEmpty()) {
                                            Iterator<T> it = list.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                Object next = it.next();
                                                CustomSticker sticker = ((CustomStickerWrapper) next).getSticker();
                                                if (sticker != null) {
                                                    id = sticker.getId();
                                                } else {
                                                    id = null;
                                                }
                                                if (Intrinsics.areEqual(id, infoStickerItem.getEffectId())) {
                                                    if (next == null) {
                                                        break;
                                                    }
                                                }
                                            }
                                            z = false;
                                            C731830SgU c731830SgU3 = C731830SgU.LIZJ;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("IM sticker hasData ");
                                            sb3.append(z);
                                            c731830SgU3.LIZ(StringBuilderCache.release(sb3));
                                            if (z) {
                                            }
                                        }
                                    }
                                    arrayList3.add(obj);
                                }
                                ArrayList arrayListLIZ = C567970M9g.LIZ(arrayList3);
                                T arrayList4 = arrayListLIZ;
                                if (arrayListLIZ == null) {
                                    arrayList4 = new ArrayList();
                                }
                                objectRef2.element = arrayList4;
                                if (myStickerRecyclerViewContainer.getRv().getAdapter() instanceof MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) {
                                    RecyclerView.Adapter adapter = myStickerRecyclerViewContainer.getRv().getAdapter();
                                    Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter");
                                    ((MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) adapter).LLLLLILLIL(objectRef.element);
                                }
                            }
                        });
                    }
                } else {
                    Iterable iterable = (Iterable) objectRef.element;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : iterable) {
                        if (!((InfoStickerItem) obj).isIMSticker()) {
                            arrayList2.add(obj);
                        }
                    }
                    ArrayList arrayListLIZ = C567970M9g.LIZ(arrayList2);
                    ?? arrayList3 = arrayListLIZ;
                    if (arrayListLIZ == null) {
                        arrayList3 = new ArrayList();
                    }
                    objectRef.element = arrayList3;
                    if (customStickerList == null) {
                        this.LIZ.LIZ(null, arrayList3);
                    } else {
                        this.LIZ.LIZ(customStickerList, (ArrayList) objectRef.element);
                    }
                }
                C1378960lsZ c1378960lsZ2 = c1378960lsZ;
                long j = jCurrentTimeMillis;
                c1378960lsZ2.LIZLLL = true;
                c1378960lsZ2.LIZJ = System.currentTimeMillis() - j;
                C1379300lt7.LIZJ(c1378960lsZ2);
            }
        }, false);
        if (EditorStickerPannelAccessIMSticker.LIZ()) {
            this.a.LJIIZILJ(new InterfaceC1379410ltI() { // from class: X.0ltS
                @Override // X.InterfaceC1379410ltI
                public final void onFail() {
                }

                @Override // X.InterfaceC1379410ltI
                public final void LIZ(CustomStickerList customStickerList) {
                    ArrayList<CustomStickerWrapper> stickerList;
                    MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter;
                    ArrayList<CustomStickerWrapper> stickerList2 = null;
                    if (customStickerList != null) {
                        stickerList = customStickerList.getStickerList();
                    } else {
                        stickerList = null;
                    }
                    boolean z = true;
                    if (stickerList != null && !stickerList.isEmpty() && (myStickerRecyclerViewAdapter = this.LIZ.n) != null) {
                        if (customStickerList != null) {
                            stickerList2 = customStickerList.getStickerList();
                        }
                        myStickerRecyclerViewAdapter.c = stickerList2;
                        myStickerRecyclerViewAdapter.notifyDataSetChanged();
                    }
                    InterfaceC1379550ltW datas = this.LIZ.c;
                    if (customStickerList == null) {
                        z = false;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    Intrinsics.checkNotNullParameter(datas, "datas");
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditStickerPanelMobHelperKt$mobEmojiDataInFav$$inlined$mobOpti$1(null, datas, z, jCurrentTimeMillis2, customStickerList), 2, null);
                }
            });
        }
    }

    public final void setLastScrollMobTimeStamp(long j) {
        this.o = j;
    }

    public final void setButton(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.f13870m = textView;
    }

    public final void setDesc(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.l = textView;
    }

    public final void setErrorView(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.j = viewGroup;
    }

    public final void setLoadingView(DoubleColorBallAnimationView doubleColorBallAnimationView) {
        Intrinsics.checkNotNullParameter(doubleColorBallAnimationView, "<set-?>");
        this.i = doubleColorBallAnimationView;
    }

    public final void setLoadingViewContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.h = frameLayout;
    }

    public final void setRv(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.g = recyclerView;
    }

    public final void setTitle(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.k = textView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.pa.ui.MyStickerRecyclerViewContainer", "com_ss_android_ugc_gamora_editor_sticker_panel_ui_MyStickerRecyclerViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(ArrayList<InfoStickerItem> newStickers) {
        Intrinsics.checkNotNullParameter(newStickers, "newStickers");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = newStickers;
        if (EditorStickerPannelAccessIMSticker.LIZ() && EnableEditorRecentlyUsedStickersFilter.LIZ()) {
            this.a.LJIL(new InterfaceC1379400ltH() { // from class: X.0ltM
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1379400ltH
                public final void onSuccess(List<CustomStickerWrapper> list) {
                    Integer numValueOf;
                    String id;
                    C731830SgU c731830SgU = C731830SgU.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IM sticker size ");
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    c731830SgU.LIZ(StringBuilderCache.release(sb));
                    Ref.ObjectRef<ArrayList<InfoStickerItem>> objectRef2 = objectRef;
                    ArrayList<InfoStickerItem> arrayList = objectRef2.element;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : arrayList) {
                        InfoStickerItem infoStickerItem = (InfoStickerItem) obj;
                        boolean z = true;
                        if (infoStickerItem.isIMSticker()) {
                            if (list != null && !list.isEmpty()) {
                                Iterator<T> it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    CustomSticker sticker = ((CustomStickerWrapper) next).getSticker();
                                    if (sticker != null) {
                                        id = sticker.getId();
                                    } else {
                                        id = null;
                                    }
                                    if (Intrinsics.areEqual(id, infoStickerItem.getEffectId())) {
                                        if (next == null) {
                                            break;
                                        }
                                    }
                                }
                                z = false;
                                C731830SgU c731830SgU2 = C731830SgU.LIZJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("IM sticker hasData ");
                                sb2.append(z);
                                c731830SgU2.LIZ(StringBuilderCache.release(sb2));
                                if (z) {
                                }
                            }
                        }
                        arrayList2.add(obj);
                    }
                    ArrayList arrayListLIZ = C567970M9g.LIZ(arrayList2);
                    T arrayList3 = arrayListLIZ;
                    if (arrayListLIZ == null) {
                        arrayList3 = new ArrayList();
                    }
                    objectRef2.element = arrayList3;
                    if (this.getRv().getAdapter() instanceof MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) {
                        RecyclerView.Adapter adapter = this.getRv().getAdapter();
                        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter");
                        ((MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) adapter).LLLLLILLIL(objectRef.element);
                    }
                }
            });
            return;
        }
        Iterable iterable = (Iterable) objectRef.element;
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!((InfoStickerItem) obj).isIMSticker()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayListLIZ = C567970M9g.LIZ(arrayList);
        T arrayList2 = arrayListLIZ;
        if (arrayListLIZ == null) {
            arrayList2 = new ArrayList();
        }
        objectRef.element = arrayList2;
        if (!(getRv().getAdapter() instanceof MyStickerRecyclerViewAdapter)) {
            return;
        }
        RecyclerView.Adapter adapter = getRv().getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter");
        ((MyStickerRecyclerViewAdapter) adapter).LLLLLILLIL((ArrayList) objectRef.element);
    }

    public final void LIZ(final CustomStickerList customStickerList, final ArrayList<InfoStickerItem> arrayList) {
        ArrayList<CustomStickerWrapper> arrayList2;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), this.f);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0llU
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                if (i == 0) {
                    return 4;
                }
                if ((!arrayList.isEmpty()) && i == arrayList.size() + 1) {
                    return 4;
                }
                return 1;
            }
        });
        getRv().setLayoutManager(gridLayoutManager);
        if (customStickerList == null || (arrayList2 = customStickerList.getStickerList()) == null) {
            arrayList2 = new ArrayList<>();
        }
        MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = new MyStickerRecyclerViewAdapter(this, arrayList2, arrayList);
        new C1380820lvZ(getRv(), new InterfaceC1380590lvC() { // from class: X.0ltU
            @Override // X.InterfaceC1380590lvC
            public final void LIZ(int i) {
                String id;
                ArrayList<CustomStickerWrapper> stickerList;
                CustomStickerWrapper customStickerWrapper;
                CustomSticker sticker;
                ArrayList<CustomStickerWrapper> stickerList2;
                CustomStickerWrapper customStickerWrapper2;
                CustomSticker sticker2;
                String id2;
                ArrayList<CustomStickerWrapper> stickerList3;
                CustomStickerWrapper customStickerWrapper3;
                CustomSticker sticker3;
                ArrayList<CustomStickerWrapper> stickerList4;
                CustomStickerWrapper customStickerWrapper4;
                CustomSticker sticker4;
                Boolean boolValueOf = null;
                if (this.LIZ.getRv().findViewHolderForAdapterPosition(i) instanceof C1379600ltb) {
                    InterfaceC1379550ltW interfaceC1379550ltW = this.LIZ.c;
                    int i2 = i + 1;
                    CustomStickerList customStickerList2 = customStickerList;
                    if (customStickerList2 != null && (stickerList4 = customStickerList2.getStickerList()) != null && (customStickerWrapper4 = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(stickerList4, i)) != null && (sticker4 = customStickerWrapper4.getSticker()) != null) {
                        id2 = sticker4.getId();
                    } else {
                        id2 = null;
                    }
                    CustomStickerList customStickerList3 = customStickerList;
                    if (customStickerList3 != null && (stickerList3 = customStickerList3.getStickerList()) != null && (customStickerWrapper3 = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(stickerList3, i)) != null && (sticker3 = customStickerWrapper3.getSticker()) != null) {
                        boolValueOf = Boolean.valueOf(sticker3.isIM());
                    }
                    EditStickerPanelMobHelperKt.LJIIJ(interfaceC1379550ltW, "我的", LiveAudienceAvatarConfig.DEFAULT, "other", id2, false, i2, null, "recent_use", boolValueOf);
                    return;
                }
                InterfaceC1379550ltW interfaceC1379550ltW2 = this.LIZ.c;
                int i3 = i + 1;
                CustomStickerList customStickerList4 = customStickerList;
                if (customStickerList4 != null && (stickerList2 = customStickerList4.getStickerList()) != null && (customStickerWrapper2 = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(stickerList2, i)) != null && (sticker2 = customStickerWrapper2.getSticker()) != null) {
                    id = sticker2.getId();
                } else {
                    id = null;
                }
                CustomStickerList customStickerList5 = customStickerList;
                if (customStickerList5 != null && (stickerList = customStickerList5.getStickerList()) != null && (customStickerWrapper = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(stickerList, i)) != null && (sticker = customStickerWrapper.getSticker()) != null) {
                    boolValueOf = Boolean.valueOf(sticker.isIM());
                }
                EditStickerPanelMobHelperKt.LJIIJ(interfaceC1379550ltW2, "我的", "custom", "custom", id, false, i3, null, "custom_add", boolValueOf);
            }
        });
        getRv().setAdapter(myStickerRecyclerViewAdapter);
        getRv().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0ltR
            public final int a;

            {
                int screenWidth = ScreenUtils.getScreenWidth(this.b.getContext());
                Context context = this.b.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                float fDip2Px = UIUtils.dip2Px(context, 24.0f);
                Context context2 = this.b.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                this.a = Math.max(0, (int) (((screenWidth - fDip2Px) - (UIUtils.dip2Px(context2, 75.5f) * 4)) / 3));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int size;
                int i;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (this.b.getRv().getAdapter() instanceof MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) {
                    RecyclerView.Adapter adapter = this.b.getRv().getAdapter();
                    Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter");
                    size = ((MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) adapter).b.size();
                } else {
                    size = 0;
                }
                if (childAdapterPosition == 0) {
                    return;
                }
                if (size > 0) {
                    if (childAdapterPosition == size + 1) {
                        return;
                    }
                    if (childAdapterPosition <= size) {
                        i = (childAdapterPosition - 1) % 4;
                    } else {
                        i = ((childAdapterPosition - 2) - size) % 4;
                    }
                } else {
                    i = (childAdapterPosition - 1) % 4;
                }
                int i2 = this.a;
                outRect.left = (i * i2) / 4;
                outRect.right = i2 - (((i + 1) * i2) / 4);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyStickerRecyclerViewContainer(Context context, InterfaceC1379250lt2 repository, InterfaceC1379660lth actions, InterfaceC1379550ltW datas, InterfaceC1379800ltv stickerClickListener, MutableLiveData pageSelectStatus) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(datas, "datas");
        Intrinsics.checkNotNullParameter(stickerClickListener, "stickerClickListener");
        Intrinsics.checkNotNullParameter(pageSelectStatus, "pageSelectStatus");
        this.a = repository;
        this.b = actions;
        this.c = datas;
        this.d = stickerClickListener;
        this.e = pageSelectStatus;
        final int i = 4;
        this.f = 4;
        FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d1fca, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lu9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setRv((RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        getRv().setPadding(0, 0, 0, 0);
        getRv().setNestedScrollingEnabled(true);
        getRv().addOnScrollListener(new ASListenerS19S0100000_29(this, 25));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.py2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setLoadingViewContainer((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        setLoadingView((DoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.error_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        setErrorView((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        setTitle((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        setDesc((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_button);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        setButton((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
        getTitle().setText(R.string.__res_0x7f11b48d);
        getDesc().setText(R.string.__res_0x7f11b489);
        getButton().setText(R.string.__res_0x7f11b495);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getButton(), new ACListenerS40S0100000_2(this, 4431));
        if (EditorStickerPannelAccessIMSticker.LIZ()) {
            this.n = new MyStickerRecyclerViewAdapter(this, new ArrayList(), new ArrayList());
            getRv().setItemAnimator(null);
            final Context context2 = getContext();
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context2, i) { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer$initRecyclerView$layoutManager$2
                @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean supportsPredictiveItemAnimations() {
                    return false;
                }
            };
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0ltV
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i2) {
                    Integer numValueOf;
                    MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = this.LIZ.n;
                    if (myStickerRecyclerViewAdapter != null && (numValueOf = Integer.valueOf(myStickerRecyclerViewAdapter.getItemViewType(i2))) != null) {
                        if (numValueOf.intValue() == 0 || numValueOf.intValue() == 2 || numValueOf.intValue() == 5) {
                            return 4;
                        }
                        return 1;
                    }
                    return 1;
                }
            });
            getRv().setLayoutManager(gridLayoutManager);
            if (EditorStickerPannelAccessIMSticker.LIZ()) {
                getRv().addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.0ltY
                    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                    public void onRequestDisallowInterceptTouchEvent(boolean z) {
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                    public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                        Intrinsics.checkNotNullParameter(rv, "rv");
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                    public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                        Boolean boolValueOf;
                        C744740T3d c744740T3d;
                        Intrinsics.checkNotNullParameter(rv, "rv");
                        Intrinsics.checkNotNullParameter(e, "e");
                        MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = this.a.n;
                        if (myStickerRecyclerViewAdapter != null && (c744740T3d = myStickerRecyclerViewAdapter.e) != null) {
                            boolValueOf = Boolean.valueOf(c744740T3d.LIZLLL());
                        } else {
                            boolValueOf = null;
                        }
                        if (C759160TjT.LIZLLL(boolValueOf)) {
                            this.a.requestDisallowInterceptTouchEvent(true);
                            return true;
                        }
                        return false;
                    }
                });
            }
            new C1380820lvZ(getRv(), new InterfaceC1380590lvC() { // from class: X.0ltT
                @Override // X.InterfaceC1380590lvC
                public final void LIZ(int i2) {
                    String id;
                    ArrayList<CustomStickerWrapper> arrayList;
                    CustomStickerWrapper customStickerWrapper;
                    CustomSticker sticker;
                    ArrayList<CustomStickerWrapper> arrayList2;
                    CustomStickerWrapper customStickerWrapper2;
                    CustomSticker sticker2;
                    String id2;
                    ArrayList<CustomStickerWrapper> arrayList3;
                    CustomStickerWrapper customStickerWrapper3;
                    CustomSticker sticker3;
                    ArrayList<CustomStickerWrapper> arrayList4;
                    CustomStickerWrapper customStickerWrapper4;
                    CustomSticker sticker4;
                    Boolean boolValueOf = null;
                    if (this.LIZ.getRv().findViewHolderForAdapterPosition(i2) instanceof C1379600ltb) {
                        MyStickerRecyclerViewContainer myStickerRecyclerViewContainer = this.LIZ;
                        InterfaceC1379550ltW interfaceC1379550ltW = myStickerRecyclerViewContainer.c;
                        int i3 = i2 + 1;
                        MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = myStickerRecyclerViewContainer.n;
                        if (myStickerRecyclerViewAdapter != null && (arrayList4 = myStickerRecyclerViewAdapter.a) != null && (customStickerWrapper4 = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(arrayList4, i2)) != null && (sticker4 = customStickerWrapper4.getSticker()) != null) {
                            id2 = sticker4.getId();
                        } else {
                            id2 = null;
                        }
                        MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter2 = this.LIZ.n;
                        if (myStickerRecyclerViewAdapter2 != null && (arrayList3 = myStickerRecyclerViewAdapter2.a) != null && (customStickerWrapper3 = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(arrayList3, i2)) != null && (sticker3 = customStickerWrapper3.getSticker()) != null) {
                            boolValueOf = Boolean.valueOf(sticker3.isIM());
                        }
                        EditStickerPanelMobHelperKt.LJIIJ(interfaceC1379550ltW, "我的", LiveAudienceAvatarConfig.DEFAULT, "other", id2, false, i3, null, "recent_use", boolValueOf);
                        return;
                    }
                    MyStickerRecyclerViewContainer myStickerRecyclerViewContainer2 = this.LIZ;
                    InterfaceC1379550ltW interfaceC1379550ltW2 = myStickerRecyclerViewContainer2.c;
                    int i4 = i2 + 1;
                    MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter3 = myStickerRecyclerViewContainer2.n;
                    if (myStickerRecyclerViewAdapter3 != null && (arrayList2 = myStickerRecyclerViewAdapter3.a) != null && (customStickerWrapper2 = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i2)) != null && (sticker2 = customStickerWrapper2.getSticker()) != null) {
                        id = sticker2.getId();
                    } else {
                        id = null;
                    }
                    MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter4 = this.LIZ.n;
                    if (myStickerRecyclerViewAdapter4 != null && (arrayList = myStickerRecyclerViewAdapter4.a) != null && (customStickerWrapper = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(arrayList, i2)) != null && (sticker = customStickerWrapper.getSticker()) != null) {
                        boolValueOf = Boolean.valueOf(sticker.isIM());
                    }
                    EditStickerPanelMobHelperKt.LJIIJ(interfaceC1379550ltW2, "我的", "custom", "custom", id, false, i4, null, "custom_add", boolValueOf);
                }
            });
            getRv().setAdapter(this.n);
            getRv().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0ltP
                public final int a;

                {
                    int screenWidth = ScreenUtils.getScreenWidth(this.b.getContext());
                    Context context3 = this.b.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    float fDip2Px = UIUtils.dip2Px(context3, 24.0f);
                    Context context4 = this.b.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    this.a = Math.max(0, (int) (((screenWidth - fDip2Px) - (UIUtils.dip2Px(context4, 75.5f) * 4)) / 3));
                }

                /* JADX WARN: Removed duplicated region for block: B:32:0x00ae  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void getItemOffsets(android.graphics.Rect r8, android.view.View r9, androidx.recyclerview.widget.RecyclerView r10, androidx.recyclerview.widget.RecyclerView.State r11) {
                    /*
                        r7 = this;
                        java.lang.String r0 = "outRect"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        java.lang.String r0 = "view"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        java.lang.String r0 = "parent"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        java.lang.String r0 = "state"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                        super.getItemOffsets(r8, r9, r10, r11)
                        int r2 = r10.getChildAdapterPosition(r9)
                        com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer r0 = r7.b
                        com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer$MyStickerRecyclerViewAdapter r0 = r0.n
                        if (r0 == 0) goto L42
                        int r0 = r0.getItemViewType(r2)
                        java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
                        if (r6 == 0) goto L43
                        int r0 = r6.intValue()
                        if (r0 == 0) goto L41
                        r1 = 2
                        if (r6 == 0) goto L43
                        int r0 = r6.intValue()
                        if (r0 == r1) goto L41
                        int r1 = r6.intValue()
                        r0 = 5
                        if (r1 != r0) goto L43
                    L41:
                        return
                    L42:
                        r6 = 0
                    L43:
                        com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer r0 = r7.b
                        androidx.recyclerview.widget.RecyclerView r0 = r0.getRv()
                        androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
                        boolean r0 = r0 instanceof com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter
                        if (r0 == 0) goto Le5
                        com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer r0 = r7.b
                        androidx.recyclerview.widget.RecyclerView r0 = r0.getRv()
                        androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
                        java.lang.String r1 = "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
                        com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer$MyStickerRecyclerViewAdapter r0 = (com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) r0
                        java.util.ArrayList<com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem> r0 = r0.b
                        int r4 = r0.size()
                        com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer r0 = r7.b
                        androidx.recyclerview.widget.RecyclerView r0 = r0.getRv()
                        androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
                        com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer$MyStickerRecyclerViewAdapter r0 = (com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) r0
                        int r0 = r0.LLLLIL()
                        int r3 = r0 + (-1)
                        com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer r0 = r7.b
                        androidx.recyclerview.widget.RecyclerView r0 = r0.getRv()
                        androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
                        com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer$MyStickerRecyclerViewAdapter r0 = (com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) r0
                        java.util.ArrayList<com.ss.android.ugc.aweme.sticker.CustomStickerWrapper> r0 = r0.c
                        if (r0 == 0) goto L93
                        r0.size()
                    L93:
                        r5 = 4
                        r1 = 1
                        if (r6 == 0) goto Ld6
                        int r0 = r6.intValue()
                        if (r0 == r1) goto Le3
                        r1 = 3
                        if (r6 == 0) goto Ld6
                        int r0 = r6.intValue()
                        if (r0 == r1) goto Lac
                        int r0 = r6.intValue()
                        if (r0 != r5) goto Ld6
                    Lac:
                        if (r4 <= 0) goto Le3
                    Lae:
                        int r4 = r4 + 2
                    Lb0:
                        X.0SgU r3 = X.C731830SgU.LIZJ
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "count : "
                        r1.append(r0)
                        r1.append(r4)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r3.LIZ(r0)
                        int r2 = r2 - r4
                        int r2 = r2 % r5
                        int r1 = r7.a
                        int r0 = r2 * r1
                        int r0 = r0 / r5
                        r8.left = r0
                        int r0 = r2 + 1
                        int r0 = r0 * r1
                        int r0 = r0 / r5
                        int r1 = r1 - r0
                        r8.right = r1
                        return
                    Ld6:
                        if (r4 <= 0) goto Lde
                        if (r3 <= 0) goto Lae
                        int r4 = r4 + 3
                        int r4 = r4 + r3
                        goto Lb0
                    Lde:
                        if (r3 <= 0) goto Le3
                        int r4 = r3 + 2
                        goto Lb0
                    Le3:
                        r4 = 1
                        goto Lb0
                    Le5:
                        r4 = 0
                        r3 = 0
                        goto L93
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1379480ltP.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
                }
            });
        }
        LIZIZ();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1230));
        this.q = C0X0R.LJ(getResources().getDrawable(R.drawable.__res_0x7f0840d4), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c27));
        UIUtils.dip2Px(CukaieManifest.LIZ(), 2.0f);
        UIUtils.dip2Px(CukaieManifest.LIZ(), 3.0f);
    }
}
