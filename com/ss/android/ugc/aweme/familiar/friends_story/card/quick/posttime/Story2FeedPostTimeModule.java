package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.posttime;

import X.AbstractC1078480e3v;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class Story2FeedPostTimeModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2FeedPostTimeModule";
    }

    public Story2FeedPostTimeModule() {
        super(R.id.y89);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC1078480e3v() { // from class: X.03kU
            @Override // X.AbstractC1078480e3v
            public final void initView(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._2zg_res_0x7f0abc0f);
            }

            @Override // X.AbstractC1078480e3v
            public final void T(C1078470e3u c1078470e3u) {
                long jVA0;
                final String string;
                super.T(c1078470e3u);
                Aweme aweme = this.j;
                if (aweme != null) {
                    if (aweme.getCreateTime() > 0) {
                        Context context = getQContext().context();
                        long createTime = aweme.getCreateTime() * 1000;
                        InterfaceC973003kT interfaceC973003kT = this.f2925m;
                        if (interfaceC973003kT != null) {
                            jVA0 = interfaceC973003kT.VA0();
                        } else {
                            jVA0 = 0;
                        }
                        long j = jVA0 - createTime;
                        if (j <= 0) {
                            string = context.getString(R.string.just_now);
                        } else if (j < 60000) {
                            long j2 = j / 1000;
                            Object[] objArr = new Object[1];
                            if (j2 == 0) {
                                j2 = 1;
                            }
                            objArr[0] = Long.valueOf(j2);
                            string = context.getString(R.string.__res_0x7f118b4f, objArr);
                        } else if (j < 3600000) {
                            string = context.getString(R.string.__res_0x7f118b4e, Long.valueOf(j / 60000));
                        } else if (j < 86400000) {
                            string = context.getString(R.string.__res_0x7f118b4c, Long.valueOf(j / 3600000));
                        } else if (j < 604800000) {
                            string = context.getString(R.string.__res_0x7f118b4a, Long.valueOf(j / 86400000));
                        } else {
                            long j3 = j - 604800000;
                            if (j3 > 0 && j3 <= 86400000) {
                                string = context.getString(R.string.__res_0x7f118b51, 1);
                            } else {
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(createTime);
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.set(6, 0);
                                calendar2.set(11, 0);
                                calendar2.set(12, 0);
                                calendar2.set(13, 0);
                                if (createTime >= calendar2.getTimeInMillis() + 86400000) {
                                    SimpleDateFormat simpleDateFormat = C207520162h.LJ;
                                    synchronized (simpleDateFormat) {
                                        string = simpleDateFormat.format(calendar.getTime());
                                    }
                                } else {
                                    SimpleDateFormat simpleDateFormat2 = C207520162h.LIZIZ;
                                    synchronized (simpleDateFormat2) {
                                        string = simpleDateFormat2.format(calendar.getTime());
                                    }
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(string)) {
                            getQuery().find(R.id._2zg_res_0x7f0abc0f).visibility(0);
                            getQuery().find(R.id._2zg_res_0x7f0abc0f).text(string);
                        } else {
                            getQuery().find(R.id._2zg_res_0x7f0abc0f).visibility(8);
                        }
                        final View view = getQuery().find(R.id._2zg_res_0x7f0abc0f).view();
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.03kV
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                View view2 = view;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("发布时间：");
                                sb.append(string);
                                view2.setContentDescription(StringBuilderCache.release(sb));
                                view.setFocusableInTouchMode(true);
                            }
                        });
                        return;
                    }
                    getQuery().find(R.id._2zg_res_0x7f0abc0f).visibility(8);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d10e9);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
