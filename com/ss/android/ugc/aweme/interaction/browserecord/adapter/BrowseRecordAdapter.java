package com.ss.android.ugc.aweme.interaction.browserecord.adapter;

import X.C01B9;
import X.C19443810vR;
import X.C19448210w9;
import X.C19452010wl;
import X.C1HGI;
import X.C941050aUG;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordListDialogFragment;
import com.ss.android.ugc.aweme.interaction.browserecord.adapter.BrowseRecordTopFloatHolder;
import com.ss.android.ugc.aweme.interaction.browserecord.expriment.TopBarText;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class BrowseRecordAdapter extends BaseAdapter<BrowseRecordAdapterItem> {
    public Aweme A;
    public boolean B;
    public boolean C;
    public String D;
    public List<String> E;
    public C19443810vR F;
    public final LifecycleOwner x;
    public final String y;
    public final String z;

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        if (view == null) {
            return 0;
        }
        return (int) UIUtils.dip2Px(view.getContext(), 75.0f);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return ((BrowseRecordAdapterItem) this.mItems.get(i)).getType();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a1  */
    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateFooterViewHolder(android.view.ViewGroup r9) {
        /*
            r8 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            android.content.Context r0 = r9.getContext()
            java.lang.String r7 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
            androidx.fragment.app.FragmentActivity r1 = com.im.infra.utils.IMExtKt.LJIJJ(r0)
            r2 = 1
            if (r1 == 0) goto La1
            X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.comment.services.CommentService r0 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
            boolean r0 = r0.LJJIJIL(r1)
            if (r0 == 0) goto La1
            r4 = 1
        L25:
            r1 = 2131100034(0x7f060182, float:1.7812438E38)
            if (r4 != r2) goto L95
            android.content.Context r0 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
            int r6 = X.C847820X7p.LIZJ(r1, r0)
        L35:
            r8.b = r6
            androidx.recyclerview.widget.RecyclerView$ViewHolder r5 = super.onCreateFooterViewHolder(r9)
            android.view.View r3 = r5.itemView
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r3 = (com.bytedance.ies.dmt.ui.widget.DmtStatusView) r3
            X.10wl r0 = X.C19452010wl.LIZIZ
            X.0diz r1 = r0.LJFF()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.A
            boolean r0 = r1.LJIIL(r0)
            if (r0 == 0) goto L6f
            X.0W34 r2 = new X.0W34
            android.content.Context r0 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
            r2.<init>(r0)
        L5e:
            com.bytedance.ies.dmt.ui.widget.DmtStatusView$Builder r0 = r3.newBuilder()
            r0.setColorMode(r4)
            r0.setEmptyView(r2)
            r3.setBuilder(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            return r5
        L6f:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = new com.bytedance.ies.dmt.ui.widget.DmtTextView
            android.content.Context r0 = r9.getContext()
            r2.<init>(r0)
            r0 = 17
            r2.setGravity(r0)
            r2.setTextColor(r6)
            r0 = 1095761920(0x41500000, float:13.0)
            r2.setTextSize(r0)
            r0 = 2131867539(0x7f11b793, float:1.9369123E38)
            java.lang.String r1 = X.C817760Vvn.LJFF(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.setText(r1)
            goto L5e
        L95:
            android.content.Context r0 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
            int r6 = X.C847820X7p.LIZ(r1, r0)
            goto L35
        La1:
            r4 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.browserecord.adapter.BrowseRecordAdapter.onCreateFooterViewHolder(android.view.ViewGroup):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 2) {
            if (i != 3) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d107a, parent, false);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ch_);
                if (textView != null) {
                    textView.setTypeface(textView.getTypeface(), 1);
                }
                LifecycleOwner lifecycleOwner = this.x;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new BrowseRecordItemHolder(lifecycleOwner, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y, this.z, this.F);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0fed, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new BrowseRecordTopFloatHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new ALambdaS869S0100000_38(this, 404));
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d107b, parent, false);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.ch_);
        if (textView2 != null) {
            textView2.setTypeface(textView2.getTypeface(), 1);
        }
        final LifecycleOwner lifecycleOwner2 = this.x;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        final String str = this.y;
        final String str2 = this.z;
        final C19443810vR c19443810vR = new C19443810vR(true, false, true, true, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return new BrowseRecordItemHolder(lifecycleOwner2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, str, str2, c19443810vR) { // from class: X.10vV
            public final LifecycleOwner w;
            public final View x;
            public final ImageView y;

            @Override // com.ss.android.ugc.aweme.interaction.browserecord.adapter.BrowseRecordItemHolder
            public final void i2() {
            }

            @Override // com.ss.android.ugc.aweme.interaction.browserecord.adapter.BrowseRecordItemHolder
            public final void h2(BrowseItem browseItem, int i2, boolean z) {
                Intrinsics.checkNotNullParameter(browseItem, "browseItem");
                super.h2(browseItem, i2, z);
                Integer sourceType = browseItem.getSourceType();
                if (sourceType != null && sourceType.intValue() == 2) {
                    ImageView imageView = this.y;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        return;
                    }
                    return;
                }
                ImageView imageView2 = this.y;
                if (imageView2 == null) {
                    return;
                }
                imageView2.setVisibility(8);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(lifecycleOwner2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, str, str2, c19443810vR);
                Intrinsics.checkNotNullParameter(lifecycleOwner2, "owner");
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "view");
                Intrinsics.checkNotNullParameter(str, "mPreviousPage");
                Intrinsics.checkNotNullParameter(c19443810vR, "config");
                this.w = lifecycleOwner2;
                this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
                this.y = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.nt2);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        BrowseRecordItemHolder browseRecordItemHolder;
        String uid;
        BrowseRecordTopFloatHolder browseRecordTopFloatHolder;
        String string;
        String str;
        boolean zContains = false;
        String uid2 = null;
        if (getBasicItemViewType(i) == 3) {
            BrowseRecordTopFloatHolder.Params guaranteedCountParam = ((BrowseRecordAdapterItem) this.mItems.get(i)).getGuaranteedCountParam();
            if (guaranteedCountParam != null && (viewHolder instanceof BrowseRecordTopFloatHolder) && (browseRecordTopFloatHolder = (BrowseRecordTopFloatHolder) viewHolder) != null) {
                int i2 = BrowseRecordTopFloatHolder.g;
                if (C941050aUG.LIZ(guaranteedCountParam.getCount(), guaranteedCountParam.getAwemeId())) {
                    if (!browseRecordTopFloatHolder.e) {
                        Drawable drawable = ContextCompat.getDrawable(browseRecordTopFloatHolder.a.getContext(), R.drawable.__res_0x7f082ecc);
                        if (drawable != null) {
                            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(browseRecordTopFloatHolder.a.getContext(), R.color.__res_0x7f061b4e));
                            browseRecordTopFloatHolder.d.setImageDrawable(drawable);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(browseRecordTopFloatHolder.d, browseRecordTopFloatHolder);
                        if (C01B9.LIZ()) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(browseRecordTopFloatHolder.a, R.id.glw);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                C19452010wl.LIZIZ.LIZIZ().LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 14, null);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(browseRecordTopFloatHolder.a, R.id.glv);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                C19452010wl.LIZIZ.LIZIZ().LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 14, null);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(browseRecordTopFloatHolder.a, R.id.f_s_res_0x7f0a2c7a);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                C19452010wl.LIZIZ.LIZIZ().LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 28, 28, null);
                            }
                        }
                        browseRecordTopFloatHolder.e = true;
                    }
                    browseRecordTopFloatHolder.a.setVisibility(0);
                    browseRecordTopFloatHolder.f = guaranteedCountParam;
                    TopBarText topBarText = (TopBarText) SettingsManager.getInstance().getValueSafely("browse_record_cold_start_tip_text", TopBarText.class, C19448210w9.LIZ);
                    if (topBarText == null) {
                        topBarText = new TopBarText();
                    }
                    if (!TextUtils.isEmpty(topBarText.getText())) {
                        String text = topBarText.getText();
                        StringBuilder sb = new StringBuilder(text);
                        str = sb;
                        if (topBarText.getInsertIndex() >= 0) {
                            str = sb;
                            if (topBarText.getInsertIndex() < text.length()) {
                                if (guaranteedCountParam.getCount() >= 10000) {
                                    sb.insert(topBarText.getInsertIndex(), C1HGI.LIZIZ(guaranteedCountParam.getCount()));
                                    str = sb;
                                } else {
                                    int insertIndex = topBarText.getInsertIndex();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(' ');
                                    sb2.append(C1HGI.LIZIZ(guaranteedCountParam.getCount()));
                                    sb2.append(' ');
                                    sb.insert(insertIndex, StringBuilderCache.release(sb2));
                                    str = sb;
                                }
                            }
                        }
                    } else {
                        if (guaranteedCountParam.getCount() >= 10000) {
                            string = browseRecordTopFloatHolder.a.getContext().getString(R.string.__res_0x7f112cdb, C1HGI.LIZIZ(guaranteedCountParam.getCount()));
                        } else {
                            string = browseRecordTopFloatHolder.a.getContext().getString(R.string.__res_0x7f112cda, C1HGI.LIZIZ(guaranteedCountParam.getCount()));
                        }
                        Intrinsics.checkNotNull(string);
                        str = string;
                    }
                    browseRecordTopFloatHolder.c.setText(str);
                    return;
                }
                return;
            }
            return;
        }
        BrowseItem mBrowseItem = ((BrowseRecordAdapterItem) this.mItems.get(i)).getMBrowseItem();
        if (mBrowseItem == null || !(viewHolder instanceof BrowseRecordItemHolder) || (browseRecordItemHolder = (BrowseRecordItemHolder) viewHolder) == null) {
            return;
        }
        browseRecordItemHolder.r = this.A;
        browseRecordItemHolder.u = this.B;
        if (!this.C) {
            User user = mBrowseItem.getUser();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(uid, this.D)) {
                zContains = true;
            } else {
                List<String> list = this.E;
                User user2 = mBrowseItem.getUser();
                if (user2 != null) {
                    uid2 = user2.getUid();
                }
                zContains = CollectionsKt___CollectionsKt.contains(list, uid2);
            }
        }
        browseRecordItemHolder.h2(mBrowseItem, i, zContains);
    }

    public BrowseRecordAdapter(BrowseRecordListDialogFragment owner, String mPreviousPage, String str) {
        C19443810vR c19443810vR;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(mPreviousPage, "mPreviousPage");
        this.x = owner;
        this.y = mPreviousPage;
        this.z = str;
        this.D = "";
        this.E = CollectionsKt__CollectionsKt.emptyList();
        if (RelationService.INSTANCE.abService().LJJIII()) {
            c19443810vR = new C19443810vR(true, true, true, false, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            c19443810vR = new C19443810vR(false, true, false, false, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        this.F = c19443810vR;
    }
}
