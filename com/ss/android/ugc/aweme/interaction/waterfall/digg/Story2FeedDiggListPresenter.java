package com.ss.android.ugc.aweme.interaction.waterfall.digg;

import X.AbstractC1078480e3v;
import X.C1060110daI;
import X.C1062680deR;
import X.C1077650e2a;
import X.C1BFL;
import X.C2219308g0;
import X.C556160Lkp;
import X.InterfaceC1067880dmp;
import X.InterfaceC2206251BGi;
import X.InterfaceC2206261BGj;
import X.InterfaceC2206281BGl;
import Y.AObjectS162S0100000_24;
import Y.AObserverS254S0100000_24;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.CharacterStyle;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.LayoutParamsExtKt;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.quick.component.digg.GlobalDiggStateManager;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.interaction.api.bean.Story2SpanInteractionType;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.span.Story2ClickSpanTextView;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.span.Story2SpanUtils;
import com.ss.android.ugc.aweme.interaction.waterfall.digg.Story2FeedDiggListPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS137S0110000_24;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class Story2FeedDiggListPresenter extends AbstractC1078480e3v {
    public Story2ClickSpanTextView p;
    public Set<C1060110daI> n = new LinkedHashSet();
    public C1062680deR o = new C1062680deR(0, false);
    public final AObjectS162S0100000_24 q = new AObjectS162S0100000_24(this, 87);

    public final Drawable Y() {
        Context context = this.d;
        Drawable drawableMutate = null;
        if (context == null) {
            return null;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f083125);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            drawableMutate = drawable.mutate();
            if (drawableMutate != null) {
                drawableMutate.setTint(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                float f = 20;
                drawableMutate.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        return drawableMutate;
    }

    public final void X() {
        String aid;
        Integer numValueOf;
        boolean z;
        String aid2;
        int iHashCode;
        AwemeStatistics statistics;
        String aid3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindDiggList [");
        Aweme aweme = this.j;
        Long lValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append("] ");
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            numValueOf = Integer.valueOf(aweme2.friendInteraction);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        Aweme aweme3 = this.j;
        if (aweme3 != null && aweme3.friendInteraction == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bindDiggList [");
            Aweme aweme4 = this.j;
            if (aweme4 != null) {
                aid3 = aweme4.getAid();
            } else {
                aid3 = null;
            }
            sb2.append(aid3);
            sb2.append("] size = ");
            sb2.append(this.n.size());
            StringBuilderCache.release(sb2);
            if (this.n.isEmpty()) {
                Story2ClickSpanTextView story2ClickSpanTextView = this.p;
                if (story2ClickSpanTextView != null) {
                    story2ClickSpanTextView.setVisibility(8);
                }
            } else {
                Story2ClickSpanTextView story2ClickSpanTextView2 = this.p;
                if (story2ClickSpanTextView2 != null) {
                    story2ClickSpanTextView2.setVisibility(0);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    int i = 0;
                    for (Object obj : this.n) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1060110daI c1060110daI = (C1060110daI) obj;
                        if (i != 0) {
                            spannableStringBuilder.append((CharSequence) ", ");
                            spannableStringBuilder.append((CharSequence) Story2SpanUtils.LIZ(story2ClickSpanTextView2, c1060110daI, this.g));
                        } else {
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) Story2SpanUtils.LIZ(story2ClickSpanTextView2, c1060110daI, this.g));
                        }
                        i = i2;
                    }
                    spannableStringBuilder.setSpan(new C2219308g0(Y()), 0, 1, 1);
                    story2ClickSpanTextView2.setMovementMethod(LinkMovementMethod.getInstance());
                    story2ClickSpanTextView2.setText(spannableStringBuilder);
                }
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("buildDiggCountView [");
            Aweme aweme5 = this.j;
            if (aweme5 != null) {
                aid2 = aweme5.getAid();
            } else {
                aid2 = null;
            }
            sb3.append(aid2);
            sb3.append("] size = ");
            sb3.append(NullableExtensionsKt.LIZIZ(Long.valueOf(this.o.LIZJ().LIZ)));
            sb3.append(' ');
            Story2ClickSpanTextView story2ClickSpanTextView3 = this.p;
            if (story2ClickSpanTextView3 != null) {
                iHashCode = story2ClickSpanTextView3.hashCode();
            } else {
                iHashCode = 0;
            }
            sb3.append(iHashCode);
            StringBuilderCache.release(sb3);
            if (NullableExtensionsKt.LIZIZ(Long.valueOf(this.o.LIZJ().LIZ)) <= 0) {
                Story2ClickSpanTextView story2ClickSpanTextView4 = this.p;
                if (story2ClickSpanTextView4 != null) {
                    story2ClickSpanTextView4.setVisibility(8);
                }
            } else {
                Story2ClickSpanTextView story2ClickSpanTextView5 = this.p;
                if (story2ClickSpanTextView5 != null) {
                    story2ClickSpanTextView5.setVisibility(0);
                }
                Context context = this.d;
                if (context != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String diggCount = C1077650e2a.LIZIZ(C1077650e2a.LIZ, this.o.LIZJ().LIZ, "0", false, false, false, 28);
                    Intrinsics.checkNotNullParameter(diggCount, "diggCount");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("  ");
                    sb4.append(diggCount);
                    sb4.append(" 人点赞");
                    SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb4));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CharacterStyle() { // from class: X.0XAP
                        public final Boolean LIZ = Boolean.TRUE;

                        @Override // android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            Boolean bool = this.LIZ;
                            if (bool != null) {
                                bool.booleanValue();
                                ds.setStyle(Paint.Style.FILL_AND_STROKE);
                                ds.setStrokeWidth(1.01f);
                            }
                        }
                    }, 0, spannableString.length(), 17);
                    spannableStringBuilder2.append((CharSequence) spannableString);
                    spannableStringBuilder2.setSpan(new C2219308g0(Y()), 0, 1, 1);
                    Story2ClickSpanTextView story2ClickSpanTextView6 = this.p;
                    if (story2ClickSpanTextView6 != null) {
                        story2ClickSpanTextView6.setText(spannableStringBuilder2);
                    }
                    Story2ClickSpanTextView story2ClickSpanTextView7 = this.p;
                    if (story2ClickSpanTextView7 != null) {
                        story2ClickSpanTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                    }
                    Story2ClickSpanTextView story2ClickSpanTextView8 = this.p;
                    if (story2ClickSpanTextView8 != null) {
                        story2ClickSpanTextView8.setMovementMethod(LinkMovementMethod.getInstance());
                    }
                }
            }
        }
        Aweme aweme6 = this.j;
        if (aweme6 != null && (statistics = aweme6.getStatistics()) != null) {
            lValueOf = Long.valueOf(statistics.getCommentCount());
        }
        if (NullableExtensionsKt.LIZIZ(lValueOf) == 0) {
            Story2ClickSpanTextView story2ClickSpanTextView9 = this.p;
            if (story2ClickSpanTextView9 != null) {
                LayoutParamsExtKt.setLayoutMarginBottom(story2ClickSpanTextView9, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            return;
        }
        Story2ClickSpanTextView story2ClickSpanTextView10 = this.p;
        if (story2ClickSpanTextView10 == null) {
            return;
        }
        LayoutParamsExtKt.setLayoutMarginBottom(story2ClickSpanTextView10, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).z4.observe(fragment, new AObserverS254S0100000_24(this, 32));
        GlobalDiggStateManager.LIZIZ(new InterfaceC1067880dmp() { // from class: com.ss.android.ugc.aweme.interaction.waterfall.digg.Story2FeedDiggListPresenter.observeVM.2
            @Override // X.InterfaceC1067880dmp
            public final void LIZIZ(Set<String> aids, boolean z) {
                String aid;
                Intrinsics.checkNotNullParameter(aids, "aids");
                Story2FeedDiggListPresenter story2FeedDiggListPresenter = Story2FeedDiggListPresenter.this;
                for (String str : aids) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDiggStateUpdate [");
                    sb.append(str);
                    sb.append("], ");
                    Aweme aweme = story2FeedDiggListPresenter.j;
                    String aid2 = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append(", ");
                    sb.append(z);
                    StringBuilderCache.release(sb);
                    Aweme aweme2 = story2FeedDiggListPresenter.j;
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    }
                    if (Intrinsics.areEqual(str, aid2)) {
                        ThreadUtilsKt.runOnMainThread(new ALambdaS137S0110000_24(story2FeedDiggListPresenter, z, 5));
                    }
                }
            }
        }, fragment);
        C556160Lkp.LIZ.LJIIIZ(this.q);
    }

    public final void Z(boolean z) {
        User curUser = AccountProxyService.userService().getCurUser();
        if (z) {
            this.o = this.o.LIZ();
            this.n.add(new C1060110daI(curUser.getUid(), curUser.getSecUid(), curUser.getNickname(), Story2SpanInteractionType.TYPE_DIGG.getValue(), 8));
        } else {
            this.o = this.o.LIZLLL();
            CollectionsKt__MutableCollectionsKt.removeAll(this.n, new ALambdaS908S0100000_24(curUser, 550));
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.p = (Story2ClickSpanTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._15l_res_0x7f0ab6b8);
        final ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(this, 195);
        SightBuilder sightBuilder = new SightBuilder();
        sightBuilder.repeatId(new InterfaceC2206281BGl() { // from class: X.0deS
            @Override // X.InterfaceC2206281BGl
            public final Object provide() {
                Aweme aweme = this.LIZ.g.c;
                if (aweme != null) {
                    return aweme.getAid();
                }
                return null;
            }
        });
        sightBuilder.minVisiblePercent(0.999f);
        sightBuilder.canDetect(new C1BFL() { // from class: X.1BDn
            @Override // X.C1BFL
            public final C1BE4 LIZ(View ancestor) {
                Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                if (ancestor instanceof RecyclerView) {
                    return new C1BE4(true, false, 6);
                }
                return new C1BE4(false, false, 6);
            }
        });
        sightBuilder.sightLog(new InterfaceC2206251BGi() { // from class: X.03e5
            @Override // X.InterfaceC2206251BGi
            public final void log(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Function1<String, Unit> function1 = aLambdaS885S0100000_1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.g.LIZ());
                sb.append(", ");
                sb.append(it);
                function1.invoke(StringBuilderCache.release(sb));
            }
        });
        sightBuilder.build(rootView).LIZIZ(new InterfaceC2206261BGj() { // from class: X.0deQ
            @Override // X.InterfaceC2206261BGj
            public final void LIZ(boolean z) {
                String aid;
                Story2FeedDiggListPresenter story2FeedDiggListPresenter;
                Aweme aweme;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                Aweme aweme2 = this.LIZ.j;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                sb.append("] sight change visible = ");
                sb.append(z);
                StringBuilderCache.release(sb);
                if (z && (aweme = (story2FeedDiggListPresenter = this.LIZ).j) != null && aweme.friendInteraction == 2) {
                    C03CV.LIZIZ.LIZ(aweme, Integer.valueOf((int) story2FeedDiggListPresenter.o.LIZ), story2FeedDiggListPresenter.g.f, "like_list", "show");
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    @Override // X.AbstractC1078480e3v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(X.C1078470e3u r10) {
        /*
            r9 = this;
            super.T(r10)
            if (r10 == 0) goto L55
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeed r0 = r10.b
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.feed.bean.InteractiveInfo r0 = r0.LJJLIIIJLJLI()
            if (r0 == 0) goto L55
            java.util.List r1 = r0.getDiggList()
            if (r1 == 0) goto L55
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L24:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.bean.DiggInfo r0 = (com.ss.android.ugc.aweme.feed.bean.DiggInfo) r0
            X.0daI r3 = new X.0daI
            java.lang.String r4 = r0.getUid()
            java.lang.String r5 = r0.getSecUid()
            java.lang.String r6 = r0.getNickname()
            java.lang.String r7 = r0.getRemarkName()
            com.ss.android.ugc.aweme.interaction.api.bean.Story2SpanInteractionType r0 = com.ss.android.ugc.aweme.interaction.api.bean.Story2SpanInteractionType.TYPE_DIGG
            int r8 = r0.getValue()
            r3.<init>(r4, r5, r6, r7, r8)
            r2.add(r3)
            goto L24
        L4f:
            java.util.Set r0 = kotlin.collections.CollectionsKt.toMutableSet(r2)
            if (r0 != 0) goto L5a
        L55:
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
        L5a:
            r9.n = r0
            X.0deR r5 = new X.0deR
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.j
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r0.getStatistics()
            if (r0 == 0) goto L8a
            long r0 = r0.getDiggCount()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L70:
            long r3 = com.im.infra.utils.NullableExtensionsKt.LIZIZ(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.j
            r2 = 0
            if (r0 == 0) goto L81
            int r1 = r0.getUserDigg()
            r0 = 1
            if (r1 != r0) goto L81
            r2 = 1
        L81:
            r5.<init>(r3, r2)
            r9.o = r5
            r9.X()
            return
        L8a:
            r0 = 0
            goto L70
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.waterfall.digg.Story2FeedDiggListPresenter.T(X.0e3u):void");
    }
}
