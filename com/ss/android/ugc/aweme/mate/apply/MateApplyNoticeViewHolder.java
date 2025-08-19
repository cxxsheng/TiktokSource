package com.ss.android.ugc.aweme.mate.apply;

import X.C1BFL;
import X.C1BGL;
import X.C233300oS;
import X.C378970Emi;
import X.C555701zM;
import X.InterfaceC2206261BGj;
import X.InterfaceC2206281BGl;
import X.InterfaceC391130FFc;
import Y.AObjectS153S0300000_8;
import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.style.LineHeightSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.mate.apply.area.MateApplyNoticeRightModule;
import com.ss.android.ugc.aweme.mate.apply.exp.MateApplyMessageConfigSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class MateApplyNoticeViewHolder extends EzViewHolder<InterfaceC391130FFc> {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public MateApplyNoticeRightModule e;
    public C378970Emi f;
    public boolean g;

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onDestroy() {
        super.onDestroy();
        MateApplyNoticeRightModule mateApplyNoticeRightModule = this.e;
        if (mateApplyNoticeRightModule != null) {
            mateApplyNoticeRightModule.LIZJ();
        }
        this.e = null;
    }

    public MateApplyNoticeViewHolder() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 422));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 420));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 421));
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MateApplyViewModel.class);
        this.d = LazyKt__LazyJVMKt.lazy(new AObjectS153S0300000_8(this, orCreateKotlinClass, orCreateKotlinClass, 1));
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onCreate() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate, isCreated: ");
        sb.append(this.g);
        RelationLog.i("Social_Friends_MateApplyNoticeViewHolder", StringBuilderCache.release(sb));
        if (this.g) {
            return;
        }
        this.g = true;
        super.onCreate();
        if (C233300oS.LIZ()) {
            this.e = new MateApplyNoticeRightModule((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.qlr), (MateApplyViewModel) this.d.getValue());
        }
        MateApplyNoticeRightModule mateApplyNoticeRightModule = this.e;
        if (mateApplyNoticeRightModule != null) {
            mateApplyNoticeRightModule.LIZIZ();
        }
    }

    public static String i2(C378970Emi c378970Emi) {
        if (C233300oS.LIZ()) {
            Map<String, C555701zM> map = MateApplyMessageConfigSetting.LIZ;
            C555701zM c555701zM = (C555701zM) ((Map) MateApplyMessageConfigSetting.LIZJ.getValue()).get(String.valueOf(c378970Emi.LJII()));
            if (c555701zM == null) {
                c555701zM = new C555701zM(null, null);
            }
            return c555701zM.LIZIZ();
        }
        return c378970Emi.LJ();
    }

    public final C1BGL h2(View view, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createSightManager, isDistinct: ");
        sb.append(z);
        RelationLog.i("Social_Friends_MateApplyNoticeViewHolder", StringBuilderCache.release(sb));
        SightBuilder sightBuilder = new SightBuilder();
        if (z) {
            sightBuilder.repeatId(new InterfaceC2206281BGl() { // from class: X.1186
                @Override // X.InterfaceC2206281BGl
                public final Object provide() {
                    C378970Emi c378970Emi = this.LIZ.f;
                    if (c378970Emi != null) {
                        return c378970Emi.getId();
                    }
                    return null;
                }
            });
        }
        sightBuilder.minVisiblePercent(0.999f);
        sightBuilder.canDetect(new C1BFL() { // from class: X.1BDo
            @Override // X.C1BFL
            public final C1BE4 LIZ(View ancestor) {
                Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                if (ancestor instanceof RecyclerView) {
                    return new C1BE4(true, false, 6);
                }
                return new C1BE4(false, false, 6);
            }
        });
        return sightBuilder.build(view);
    }

    public static void k2(DuxTextView duxTextView, String str) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMultiRowMessage, content is empty: ");
        int i = 0;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        RelationLog.i("Social_Friends_MateApplyNoticeViewHolder", StringBuilderCache.release(sb));
        if (str.length() == 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        final int iLJ = (int) DuxUnitExtensionKt.LJ(8);
        Iterator it = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"\n"}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            int length = i + ((String) it.next()).length();
            if (length < str.length()) {
                spannableStringBuilder.setSpan(new LineHeightSpan(iLJ) { // from class: X.0FQ0
                    public final int a;

                    {
                        this.a = iLJ;
                    }

                    @Override // android.text.style.LineHeightSpan
                    public final void chooseHeight(CharSequence charSequence, int i2, int i3, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
                        if (fontMetricsInt != null) {
                            int i6 = (int) (this.a * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
                            fontMetricsInt.descent += i6;
                            fontMetricsInt.bottom += i6;
                        }
                    }
                }, length, length + 1, 33);
            }
            i = length + 1;
        }
        if (duxTextView != null) {
            duxTextView.setText(spannableStringBuilder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j2(com.ss.android.ugc.aweme.profile.model.User r15, java.lang.String r16) {
        /*
            r14 = this;
            if (r15 != 0) goto L3
            return
        L3:
            android.content.Context r1 = r14.getContext()
            java.lang.String r0 = "aweme://user/profile/"
            com.bytedance.router.SmartRoute r2 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            java.lang.String r1 = "uid"
            java.lang.String r0 = r15.getUid()
            r2.withParam(r1, r0)
            java.lang.String r1 = "sec_user_id"
            java.lang.String r0 = r15.getSecUid()
            r2.withParam(r1, r0)
            java.lang.String r6 = "enter_from"
            java.lang.String r5 = "friend_application_list"
            r2.withParam(r6, r5)
            r2.open()
            X.0Emi r2 = r14.f
            r3 = 0
            if (r2 == 0) goto Lcb
            r2.LJII = r3
            com.bytedance.ies.ezlist.adapter.EzListAdapter r7 = r14.getAdapter()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.mate.apply.MateApplyListAdapter"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r0)
            r7.getClass()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getItemPosition, applyItem: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r4 = "Social_Friends_MateApplyListAdapter"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r4, r0)
            com.bytedance.ies.ezviewmodel.list.EzListViewModel r0 = r7.LLLLJI()
            X.0X7q r0 = r0.getData()
            java.util.List r0 = r0.getData()
            int r2 = r0.indexOf(r2)
            if (r2 >= 0) goto Lcd
            java.lang.String r0 = "getItemPosition, item not found, return -1"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r4, r0)
        L68:
            X.0Emi r4 = r14.f
            if (r4 == 0) goto Lc8
            java.lang.String r0 = "enterMethod"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r7 = "enter_personal_detail"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            r2.appendParam(r6, r5)
            java.lang.String r0 = "enter_method"
            r2.appendParam(r0, r1)
            int r1 = r4.LJII()
            com.ss.android.ugc.aweme.mate.apply.MateApplyStatusEnum r0 = com.ss.android.ugc.aweme.mate.apply.MateApplyStatusEnum.MATE_APPLY_ADDED_FIRST
            int r0 = r0.getValue()
            if (r1 == r0) goto L95
            com.ss.android.ugc.aweme.mate.apply.MateApplyStatusEnum r0 = com.ss.android.ugc.aweme.mate.apply.MateApplyStatusEnum.MATE_APPLY_ADDED_AGREED
            int r0 = r0.getValue()
            if (r1 != r0) goto L96
        L95:
            r3 = 1
        L96:
            java.lang.String r0 = "is_friend"
            r2.appendParam(r0, r3)
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.LJIIIIZZ()
            if (r0 == 0) goto Lc9
            java.lang.String r1 = r0.getUid()
        La5:
            java.lang.String r0 = "to_user_id"
            r2.appendParam(r0, r1)
            int r0 = r4.LJII()
            java.lang.String r1 = X.C382300Es5.LIZIZ(r0)
            java.lang.String r0 = "to_status"
            r2.appendParam(r0, r1)
            java.util.Map r8 = r2.builder()
            java.lang.String r9 = "com.ss.android.ugc.aweme.mate.apply.MateApplyMobUtils"
            java.lang.String r10 = "com.ss.android.ugc.aweme.mate.apply.MateApplyMobUtils"
            java.lang.String r11 = "enterPersonalDetail"
            java.lang.String r12 = "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/mate/apply/MateApplyInfo;)V"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
        Lc8:
            return
        Lc9:
            r1 = 0
            goto La5
        Lcb:
            r2 = 0
            goto Le9
        Lcd:
            X.0XGc<Key, Value> r0 = r7.i
            if (r0 == 0) goto Lf2
            boolean r0 = r0.LIZJ
        Ld3:
            int r2 = r2 + r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getItemPosition, position: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.utils.RelationLog.i(r4, r0)
            if (r2 < 0) goto L68
        Le9:
            com.bytedance.ies.ezlist.adapter.EzListAdapter r0 = r14.getAdapter()
            r0.notifyItemChanged(r2)
            goto L68
        Lf2:
            r0 = 0
            goto Ld3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.apply.MateApplyNoticeViewHolder.j2(com.ss.android.ugc.aweme.profile.model.User, java.lang.String):void");
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        RelationLog.i("Social_Friends_MateApplyNoticeViewHolder", "createView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d23c0, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initSightManager, openDebugLog: ");
        sb.append(false);
        RelationLog.i("Social_Friends_MateApplyNoticeViewHolder", StringBuilderCache.release(sb));
        C1BGL c1bglH2 = h2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, true);
        C1BGL c1bglH22 = h2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
        c1bglH2.LIZIZ(new InterfaceC2206261BGj() { // from class: X.0Eea
            @Override // X.InterfaceC2206261BGj
            public final void LIZ(boolean z) {
                C378970Emi c378970Emi;
                String uid;
                if (z && (c378970Emi = this.LIZ.f) != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    User userLJIIIIZZ = c378970Emi.LJIIIIZZ();
                    if (userLJIIIIZZ != null) {
                        uid = userLJIIIIZZ.getUid();
                    } else {
                        uid = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                    eventMapBuilderNewBuilder.appendParam("relation_tag", C382300Es5.LIZ(c378970Emi.LJIIIIZZ()));
                    eventMapBuilderNewBuilder.appendParam("to_status", C382300Es5.LIZIZ(c378970Emi.LJII()));
                    eventMapBuilderNewBuilder.appendParam("is_unread", c378970Emi.LJII ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("is_comment", C1748690vUu.LIZIZ(c378970Emi.LJI()) ? 1 : 0);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_request_cell_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.apply.MateApplyMobUtils", "com.ss.android.ugc.aweme.mate.apply.MateApplyMobUtils", "mateApplyCellShow", "(Lcom/ss/android/ugc/aweme/mate/apply/MateApplyInfo;)V", "0");
                }
            }
        });
        c1bglH22.LIZIZ(new InterfaceC2206261BGj() { // from class: X.1184
            @Override // X.InterfaceC2206261BGj
            public final void LIZ(boolean z) {
                MateApplyNoticeRightModule mateApplyNoticeRightModule;
                if (z && (mateApplyNoticeRightModule = this.LIZ.e) != null) {
                    RelationLog.i("Social_Friends_MateApplyNoticeRightModule", "onCellShow called");
                    mateApplyNoticeRightModule.LIZ().LIZIZ(new C194925117w(mateApplyNoticeRightModule.LIZJ, mateApplyNoticeRightModule.LIZIZ));
                }
            }
        });
        if (!C233300oS.LIZ() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qlr)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(UtilityKotlinExtentionsKt.getDpInt(12), 0, UtilityKotlinExtentionsKt.getDpInt(12), 0);
        }
        if (!C233300oS.LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.arrow)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0213  */
    /* JADX WARN: Type inference failed for: r0v232, types: [T, java.lang.String] */
    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(X.InterfaceC391130FFc r18, int r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 1959
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.apply.MateApplyNoticeViewHolder.onBind(java.lang.Object, int, java.util.List):void");
    }
}
