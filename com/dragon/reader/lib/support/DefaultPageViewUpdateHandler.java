package com.dragon.reader.lib.support;

import X.InterfaceC2216991Bj4;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.view.PageViewLayout;
import com.dragon.reader.lib.exception.ReaderInterruptException;
import com.dragon.reader.lib.interfaces.IPageViewUpdateHandler;
import com.dragon.reader.lib.model.PageViewUpdateArgs;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.util.ReaderUtils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes43.dex */
public class DefaultPageViewUpdateHandler implements IPageViewUpdateHandler {
    public ReaderClient client;

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public final void onDestroy() {
        this.client = null;
    }

    public void updateLoadingRes(View view) {
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public final void onClientAttach(ReaderClient readerClient) {
        this.client = readerClient;
    }

    public static void LJFF(PageViewLayout pageViewLayout) {
        Object tag = pageViewLayout.getTag(R.id.wv2);
        if (tag instanceof InterfaceC2216991Bj4) {
            ((InterfaceC2216991Bj4) tag).hide();
        } else {
            if (!(tag instanceof View)) {
                return;
            }
            ((View) tag).setVisibility(8);
        }
    }

    public View getLoadingView(PageViewLayout pageViewLayout) {
        View progressBar = new ProgressBar(pageViewLayout.getContext());
        int iDp2px = ReaderUtils.dp2px(pageViewLayout.getContext(), 100);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDp2px, iDp2px);
        layoutParams.gravity = 17;
        pageViewLayout.addView(progressBar, layoutParams);
        return progressBar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dragon.reader.lib.interfaces.IPageViewUpdateHandler
    public void onHandle(PageViewUpdateArgs pageViewUpdateArgs) {
        View view;
        PageViewLayout viewLayout = pageViewUpdateArgs.getViewLayout();
        IDragonPage data = pageViewUpdateArgs.getData();
        if (data == null) {
            viewLayout.setPageData(null);
            return;
        }
        Object tag = data.getTag("key_reader_error_throwable");
        if ((tag instanceof Throwable) && !(tag instanceof ReaderInterruptException)) {
            Throwable th = (Throwable) tag;
            LJFF(viewLayout);
            Object tag2 = viewLayout.getTag(R.id.vgv);
            if (tag2 instanceof View) {
                ((View) tag2).setVisibility(0);
            } else {
                View errorView = getErrorView(viewLayout, th);
                if (viewLayout.indexOfChild(errorView) == -1) {
                    viewLayout.addView(errorView);
                }
                viewLayout.setTag(R.id.vgv, errorView);
            }
            viewLayout.setPageData(data);
            return;
        }
        if (data.getLineList().isEmpty()) {
            Object tag3 = viewLayout.getTag(R.id.vgv);
            if (tag3 instanceof View) {
                ((View) tag3).setVisibility(8);
            }
            Object tag4 = viewLayout.getTag(R.id.wv2);
            if (tag4 instanceof View) {
                view = (View) tag4;
            } else {
                View loadingView = getLoadingView(viewLayout);
                if (viewLayout.indexOfChild(loadingView) == -1) {
                    viewLayout.addView(loadingView);
                }
                viewLayout.setTag(R.id.wv2, loadingView);
                view = loadingView;
            }
            updateLoadingRes(view);
            if (view instanceof InterfaceC2216991Bj4) {
                ((InterfaceC2216991Bj4) view).show();
            } else {
                view.setVisibility(0);
            }
            viewLayout.setPageData(data);
            return;
        }
        viewLayout.setPageData(data);
        LJFF(viewLayout);
        Object tag5 = viewLayout.getTag(R.id.vgv);
        if (!(tag5 instanceof View)) {
            return;
        }
        ((View) tag5).setVisibility(8);
    }

    public View getErrorView(PageViewLayout pageViewLayout, Throwable th) {
        TextView textView = new TextView(pageViewLayout.getContext());
        textView.setTextSize(ReaderUtils.LJI(pageViewLayout.getContext(), 15.0f));
        textView.setText(th.getMessage());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        pageViewLayout.addView(textView, layoutParams);
        return textView;
    }
}
