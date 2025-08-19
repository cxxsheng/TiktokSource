package com.bytedance.ies.bullet.ui.common;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import kotlin.Deprecated;

/* loaded from: classes26.dex */
public interface IBulletViewProvider {

    public interface IBulletTitleBar {

        /* loaded from: classes45.dex */
        public static final class DefaultImpls {
            public static ImageView getBackView(IBulletTitleBar iBulletTitleBar) {
                return null;
            }

            public static ImageView getCloseAllView(IBulletTitleBar iBulletTitleBar) {
                return null;
            }

            public static ImageView getMoreButtonView(IBulletTitleBar iBulletTitleBar) {
                return null;
            }

            public static ImageView getReportView(IBulletTitleBar iBulletTitleBar) {
                return null;
            }

            public static ImageView getShareView(IBulletTitleBar iBulletTitleBar) {
                return null;
            }

            public static TextView getTitleView(IBulletTitleBar iBulletTitleBar) {
                return null;
            }
        }

        ImageView getBackView();

        ImageView getCloseAllView();

        ImageView getMoreButtonView();

        ImageView getReportView();

        ImageView getShareView();

        View getTitleBarRoot();

        TextView getTitleView();

        void setDefaultTitle(CharSequence charSequence);

        void setTitleBarBackgroundColor(int i);
    }

    public interface IBulletTitleBarProvider {

        public static final class DefaultImpls {
            public static IBulletTitleBar provideTitleBar(IBulletTitleBarProvider iBulletTitleBarProvider) {
                return null;
            }
        }

        BDXPageModel getInitParams();

        View initWithParams(Context context, Uri uri, BDXPageModel bDXPageModel);

        IBulletTitleBar provideTitleBar();

        void setBackListener(View.OnClickListener onClickListener);

        void setCloseAllListener(View.OnClickListener onClickListener);

        void setDefaultTitle(CharSequence charSequence);
    }

    IBulletTitleBarProvider offerTitleBarProvider();

    @Deprecated(message = "get the error view from PageConfig")
    View provideErrorView();

    @Deprecated(message = "get the loading view from PageConfig")
    View provideLoadingView();
}
